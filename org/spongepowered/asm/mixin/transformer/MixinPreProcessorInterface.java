package org.spongepowered.asm.mixin.transformer;

import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.transformer.throwables.InvalidInterfaceMixinException;
import org.spongepowered.asm.util.Bytecode;

class MixinPreProcessorInterface extends MixinPreProcessorStandard {
   MixinPreProcessorInterface(MixinInfo mixin, MixinInfo.MixinClassNode classNode) {
      super(mixin, classNode);
   }

   protected void prepareMethod(MixinInfo.MixinMethodNode mixinMethod, ClassInfo.Method method) {
      boolean isPublic = Bytecode.hasFlag((MethodNode)mixinMethod, 1);
      MixinEnvironment.Feature injectorsInInterfaceMixins = MixinEnvironment.Feature.INJECTORS_IN_INTERFACE_MIXINS;
      MixinEnvironment.CompatibilityLevel currentLevel = MixinEnvironment.getCompatibilityLevel();
      MixinEnvironment.CompatibilityLevel requiredLevelSynthetic = MixinEnvironment.CompatibilityLevel.requiredFor(2);
      if (!isPublic && mixinMethod.isSynthetic()) {
         if (currentLevel.isLessThan(requiredLevelSynthetic)) {
            throw new InvalidInterfaceMixinException(this.mixin, String.format("Interface mixin contains a synthetic private method but compatibility level %s is required! Found %s in %s", requiredLevelSynthetic, method, this.mixin));
         }
      } else {
         if (!isPublic) {
            MixinEnvironment.CompatibilityLevel requiredLevelPrivate = MixinEnvironment.CompatibilityLevel.requiredFor(4);
            if (currentLevel.isLessThan(requiredLevelPrivate)) {
               throw new InvalidInterfaceMixinException(this.mixin, String.format("Interface mixin contains a private method but compatibility level %s is required! Found %s in %s", requiredLevelPrivate, method, this.mixin));
            }
         }

         AnnotationNode injectorAnnotation = InjectionInfo.getInjectorAnnotation(this.mixin, mixinMethod);
         if (injectorAnnotation == null) {
            super.prepareMethod(mixinMethod, method);
         } else if (injectorsInInterfaceMixins.isAvailable() && !injectorsInInterfaceMixins.isEnabled()) {
            throw new InvalidInterfaceMixinException(this.mixin, String.format("Interface mixin contains an injector but Feature.INJECTORS_IN_INTERFACE_MIXINS is disabled! Found %s in %s", method, this.mixin));
         } else {
            if (isPublic && !currentLevel.supports(4) && currentLevel.supports(2)) {
               Bytecode.setVisibility((MethodNode)mixinMethod, Bytecode.Visibility.PRIVATE);
               mixinMethod.access |= 4096;
            }

         }
      }
   }

   protected boolean validateField(MixinTargetContext context, FieldNode field, AnnotationNode shadow) {
      if (!Bytecode.isStatic(field)) {
         throw new InvalidInterfaceMixinException(this.mixin, String.format("Interface mixin contains an instance field! Found %s in %s", field.name, this.mixin));
      } else {
         return super.validateField(context, field, shadow);
      }
   }
}
