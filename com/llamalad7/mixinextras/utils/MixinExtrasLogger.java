package com.llamalad7.mixinextras.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.spongepowered.asm.service.IMixinService;
import org.spongepowered.asm.service.MixinService;

public interface MixinExtrasLogger {
   void warn(String var1, Object... var2);

   void info(String var1, Object... var2);

   void debug(String var1, Object... var2);

   void error(String var1, Throwable var2);

   static MixinExtrasLogger get(String name) {
      Object impl;
      try {
         IMixinService service = MixinService.getService();
         Method getLogger = service.getClass().getMethod("getLogger", String.class);
         impl = getLogger.invoke(service, "MixinExtras|" + name);
      } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e1) {
         try {
            impl = Class.forName("org.apache.logging.log4j.LogManager").getMethod("getLogger", String.class).invoke((Object)null, name);
         } catch (InvocationTargetException | IllegalAccessException | NoSuchMethodException | ClassNotFoundException e2) {
            RuntimeException e = new IllegalStateException("Could not get logger! Please inform LlamaLad7!");
            e.addSuppressed(e1);
            e.addSuppressed(e2);
            throw e;
         }
      }

      return (MixinExtrasLogger)Proxy.newProxyInstance(MixinExtrasLogger.class.getClassLoader(), new Class[]{MixinExtrasLogger.class}, (proxy, method, args) -> impl.getClass().getMethod(method.getName(), method.getParameterTypes()).invoke(impl, args));
   }
}
