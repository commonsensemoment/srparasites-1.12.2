package com.llamalad7.mixinextras.utils;

import java.lang.reflect.Field;

interface InternalField<O, T> {
   T get(O var1);

   void set(O var1, T var2);

   static <O, T> InternalField<O, T> of(final Class<?> clazz, final String name) {
      final Field impl;
      try {
         impl = clazz.getDeclaredField(name);
      } catch (NoSuchFieldException e) {
         throw new RuntimeException(String.format("Failed to find field %s::%s! Please report to LlamaLad7!", clazz, name), e);
      }

      impl.setAccessible(true);
      return new InternalField<O, T>() {
         public T get(O owner) {
            try {
               return (T)impl.get(owner);
            } catch (IllegalAccessException e) {
               throw new RuntimeException(String.format("Failed to get %s::%s on %s! Please report to LlamaLad7!", clazz, name, owner), e);
            }
         }

         public void set(O owner, T newValue) {
            try {
               impl.set(owner, newValue);
            } catch (IllegalAccessException e) {
               throw new RuntimeException(String.format("Failed to set %s::%s to %s on %s! Please report to LlamaLad7!", clazz, name, newValue, owner), e);
            }
         }
      };
   }

   static <O, T> InternalField<O, T> of(String clazz, String name) {
      try {
         return of(Class.forName(clazz), name);
      } catch (ClassNotFoundException e) {
         throw new RuntimeException(String.format("Failed to find class %s! Please report to LlamaLad7!", clazz), e);
      }
   }
}
