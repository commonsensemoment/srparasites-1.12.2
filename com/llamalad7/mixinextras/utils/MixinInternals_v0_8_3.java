package com.llamalad7.mixinextras.utils;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;

public class MixinInternals_v0_8_3 {
   private static final InternalField<InjectionInfo, List<?>> INJECTION_INFO_SELECTED_TARGETS = InternalField.of(InjectionInfo.class, "targets");
   private static final InternalField<Object, MethodNode> SELECTED_TARGET_METHOD = InternalField.of("org.spongepowered.asm.mixin.injection.struct.InjectionInfo$SelectedTarget", "method");

   public static Collection<MethodNode> getTargets(InjectionInfo info) {
      Stream var10000 = ((List)INJECTION_INFO_SELECTED_TARGETS.get(info)).stream();
      InternalField var10001 = SELECTED_TARGET_METHOD;
      Objects.requireNonNull(var10001);
      return (Collection)var10000.map(var10001::get).collect(Collectors.toList());
   }
}
