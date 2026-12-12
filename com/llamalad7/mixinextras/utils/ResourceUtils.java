package com.llamalad7.mixinextras.utils;

import java.io.InputStream;
import org.spongepowered.asm.service.MixinService;

class ResourceUtils {
   public static InputStream getResourceAsStream(String name) {
      InputStream result = MixinService.getService().getResourceAsStream(name);
      if (result != null) {
         return result;
      } else {
         ClassLoader oldTccl = Thread.currentThread().getContextClassLoader();
         Thread.currentThread().setContextClassLoader(ResourceUtils.class.getClassLoader());

         InputStream var3;
         try {
            var3 = MixinService.getService().getResourceAsStream(name);
         } finally {
            Thread.currentThread().setContextClassLoader(oldTccl);
         }

         return var3;
      }
   }
}
