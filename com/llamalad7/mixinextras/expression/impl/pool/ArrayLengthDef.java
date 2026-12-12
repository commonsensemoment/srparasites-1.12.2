package com.llamalad7.mixinextras.expression.impl.pool;

import org.objectweb.asm.tree.AbstractInsnNode;

class ArrayLengthDef implements SimpleMemberDefinition {
   public boolean matches(AbstractInsnNode insn) {
      return insn.getOpcode() == 190;
   }
}
