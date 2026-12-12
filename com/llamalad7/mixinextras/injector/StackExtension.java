package com.llamalad7.mixinextras.injector;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.injection.struct.Target;

public class StackExtension {
   private final MethodNode target;

   public StackExtension(Target target) {
      this.target = target.method;
   }

   public void receiver(boolean isStatic) {
      if (!isStatic) {
         ++this.target.maxStack;
      }

   }

   public void capturedArgs(Type[] argTypes, int argCount) {
      for(int i = 0; i < argCount; ++i) {
         MethodNode var10000 = this.target;
         var10000.maxStack += argTypes[i].getSize();
      }

   }

   public void extra(int size) {
      MethodNode var10000 = this.target;
      var10000.maxStack += size;
   }

   public void ensureAtLeast(int size) {
      if (this.target.maxStack < size) {
         this.target.maxStack = size;
      }

   }
}
