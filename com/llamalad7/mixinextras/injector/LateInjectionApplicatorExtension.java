package com.llamalad7.mixinextras.injector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.transformer.ext.IExtension;
import org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext;

public class LateInjectionApplicatorExtension implements IExtension {
   private static final Map<ITargetClassContext, Map<String, List<Runnable[]>>> QUEUED_INJECTIONS = Collections.synchronizedMap(new HashMap());

   static void offerInjection(ITargetClassContext targetClassContext, LateApplyingInjectorInfo injectorInfo) {
      Map<String, List<Runnable[]>> map = (Map)QUEUED_INJECTIONS.computeIfAbsent(targetClassContext, (k) -> initializeMap());
      List var10000 = (List)map.get(injectorInfo.getLateInjectionType());
      Runnable[] var10001 = new Runnable[2];
      Objects.requireNonNull(injectorInfo);
      var10001[0] = injectorInfo::lateInject;
      Objects.requireNonNull(injectorInfo);
      var10001[1] = injectorInfo::latePostInject;
      var10000.add(var10001);
   }

   public boolean checkActive(MixinEnvironment environment) {
      return true;
   }

   public void preApply(ITargetClassContext context) {
   }

   public void postApply(ITargetClassContext context) {
      Map<String, List<Runnable[]>> relevant = (Map)QUEUED_INJECTIONS.get(context);
      if (relevant != null) {
         for(List<Runnable[]> queuedInjections : relevant.values()) {
            for(Runnable[] injection : queuedInjections) {
               injection[0].run();
            }

            for(Runnable[] injection : queuedInjections) {
               injection[1].run();
            }
         }

         QUEUED_INJECTIONS.remove(context);
      }
   }

   public void export(MixinEnvironment env, String name, boolean force, ClassNode classNode) {
   }

   private static Map<String, List<Runnable[]>> initializeMap() {
      Map<String, List<Runnable[]>> result = new LinkedHashMap();
      result.put("ModifyExpressionValue", new ArrayList());
      result.put("WrapWithCondition", new ArrayList());
      result.put("WrapOperation", new ArrayList());
      return result;
   }
}
