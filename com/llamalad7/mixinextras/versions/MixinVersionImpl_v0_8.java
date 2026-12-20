package com.llamalad7.mixinextras.versions;

import java.util.Collection;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfig;
import org.spongepowered.asm.mixin.injection.modify.LocalVariableDiscriminator;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.MemberInfo;
import org.spongepowered.asm.mixin.injection.struct.Target;
import org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException;
import org.spongepowered.asm.mixin.refmap.IMixinContext;

public class MixinVersionImpl_v0_8 extends MixinVersion {
   public RuntimeException makeInvalidInjectionException(InjectionInfo info, String message) {
      return new InvalidInjectionException(info, message);
   }

   public IMixinContext getMixin(InjectionInfo info) {
      return info.getContext();
   }

   public LocalVariableDiscriminator.Context makeLvtContext(InjectionInfo info, Type returnType, boolean argsOnly, Target target, AbstractInsnNode node) {
      return new LocalVariableDiscriminator.Context(returnType, argsOnly, target, node);
   }

   public void preInject(InjectionInfo info) {
      throw new AssertionError("Cannot preInject until 0.8.3");
   }

   public AnnotationNode getAnnotation(InjectionInfo info) {
      return info.getAnnotation();
   }

   public int getOrder(InjectionInfo info) {
      throw new AssertionError("Cannot getOrder until 0.8.7");
   }

   public Collection<Target> getTargets(InjectionInfo info) {
      IMixinContext mixin = MixinVersion.getInstance().getMixin(info);
      Stream var10000 = info.getTargets().stream();
      Objects.requireNonNull(mixin);
      return (Collection)var10000.map(mixin::getTargetMethod).collect(Collectors.toList());
   }

   public MemberInfo parseMemberInfo(String targetSelector, InjectionInfo info) {
      return MemberInfo.parse(targetSelector, info.getContext().getReferenceMapper(), info.getContext().getClassRef());
   }

   public <T> T getDecoration(IMixinConfig config, String key, T defaultValue) {
      return defaultValue;
   }
}
