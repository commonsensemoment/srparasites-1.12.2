package com.llamalad7.mixinextras.versions;

import com.llamalad7.mixinextras.utils.MixinInternals_v0_8_6;
import java.util.Collection;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.Target;
import org.spongepowered.asm.mixin.transformer.MixinTargetContext;

public class MixinVersionImpl_v0_8_6 extends MixinVersionImpl_v0_8_4 {
   public Collection<Target> getTargets(InjectionInfo info) {
      MixinTargetContext mixin = (MixinTargetContext)MixinVersion.getInstance().getMixin(info);
      Stream var10000 = MixinInternals_v0_8_6.getTargets(info).stream();
      Objects.requireNonNull(mixin);
      return (Collection)var10000.map(mixin::getTargetMethod).collect(Collectors.toList());
   }
}
