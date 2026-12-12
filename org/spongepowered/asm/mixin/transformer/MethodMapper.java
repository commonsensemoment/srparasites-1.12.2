package org.spongepowered.asm.mixin.transformer;

import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.logging.ILogger;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.service.MixinService;
import org.spongepowered.asm.util.Counter;

class MethodMapper {
   private static final ILogger logger = MixinService.getService().getLogger("mixin");
   private static final List<String> classes = new ArrayList();
   private static final Map<String, Counter> methods = new HashMap();
   private final ClassInfo info;
   private int nextUniqueMethodIndex;
   private int nextUniqueFieldIndex;

   public MethodMapper(MixinEnvironment env, ClassInfo info) {
      this.info = info;
   }

   public ClassInfo getClassInfo() {
      return this.info;
   }

   public void remapHandlerMethod(MixinInfo mixin, MethodNode handler, ClassInfo.Method method) {
      if (handler instanceof MixinInfo.MixinMethodNode && ((MixinInfo.MixinMethodNode)handler).isInjector()) {
         if (method.isUnique()) {
            logger.warn("Redundant @Unique on injector method {} in {}. Injectors are implicitly unique", method, mixin);
         }

         if (method.isRenamed()) {
            handler.name = method.getName();
         } else {
            String handlerName = this.getHandlerName(mixin, (MixinInfo.MixinMethodNode)handler);
            handler.name = method.conform(handlerName);
         }
      }
   }

   public String getHandlerName(MixinInfo mixin, MixinInfo.MixinMethodNode method) {
      String prefix = InjectionInfo.getInjectorPrefix(method.getInjectorAnnotation());
      String classUID = getClassUID(method.getOwner().getClassRef());
      String methodUID = getMethodUID(method.name, method.desc, !method.isSurrogate());
      return String.format("%s$%s%s%s$%s", prefix, getMixinSourceId(mixin, "$"), classUID, methodUID, method.name);
   }

   public String getUniqueName(MixinInfo mixin, MethodNode method, String sessionId, boolean preservePrefix) {
      String uniqueIndex = Integer.toHexString(this.nextUniqueMethodIndex++);
      String pattern = preservePrefix ? "%3$s_$md$%2$s%1$s$%4$s" : "md%s$%s%s$%s";
      return String.format(pattern, sessionId.substring(30), getMixinSourceId(mixin, "$"), method.name, uniqueIndex);
   }

   public String getUniqueName(MixinInfo mixin, FieldNode field, String sessionId) {
      String uniqueIndex = Integer.toHexString(this.nextUniqueFieldIndex++);
      return String.format("fd%s$%s%s$%s", sessionId.substring(30), getMixinSourceId(mixin, "$"), field.name, uniqueIndex);
   }

   private static String getMixinSourceId(MixinInfo mixin, String separator) {
      String sourceId = mixin.getConfig().getCleanSourceId();
      if (sourceId == null) {
         return "";
      } else {
         if (sourceId.length() > 12) {
            sourceId = sourceId.substring(0, 12);
         }

         return String.format("%s%s", sourceId, separator);
      }
   }

   private static String getClassUID(String classRef) {
      int index = classes.indexOf(classRef);
      if (index < 0) {
         index = classes.size();
         classes.add(classRef);
      }

      return finagle(index);
   }

   private static String getMethodUID(String name, String desc, boolean increment) {
      String descriptor = String.format("%s%s", name, desc);
      Counter id = (Counter)methods.get(descriptor);
      if (id == null) {
         id = new Counter();
         methods.put(descriptor, id);
      } else if (increment) {
         ++id.value;
      }

      return String.format("%03x", id.value);
   }

   private static String finagle(int index) {
      String hex = Integer.toHexString(index);
      StringBuilder sb = new StringBuilder();

      for(int pos = 0; pos < hex.length(); ++pos) {
         char c = hex.charAt(pos);
         char var5;
         sb.append(var5 = (char)(c + (c < ':' ? 49 : 10)));
      }

      return Strings.padStart(sb.toString(), 3, 'z');
   }
}
