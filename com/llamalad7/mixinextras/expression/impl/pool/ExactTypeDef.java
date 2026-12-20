package com.llamalad7.mixinextras.expression.impl.pool;

import org.objectweb.asm.Type;

class ExactTypeDef implements TypeDefinition {
   private final Type type;

   ExactTypeDef(Type type) {
      this.type = type;
   }

   public boolean matches(Type type) {
      return this.type.equals(type);
   }
}
