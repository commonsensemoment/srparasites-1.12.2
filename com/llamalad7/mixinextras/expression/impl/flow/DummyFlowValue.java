package com.llamalad7.mixinextras.expression.impl.flow;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;

public class DummyFlowValue extends FlowValue {
   public static final FlowValue UNINITIALIZED;

   public DummyFlowValue(Type type) {
      super(type, (AbstractInsnNode)null, (FlowValue[])null);
   }

   public void addChild(FlowValue value, int index) {
   }

   public void finish() {
   }

   public AbstractInsnNode getInsn() {
      throw ComplexDataException.INSTANCE;
   }

   public FlowValue getInput(int index) {
      throw ComplexDataException.INSTANCE;
   }

   public int inputCount() {
      return 0;
   }

   public void mergeInputs(FlowValue[] newInputs, FlowContext ctx) {
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else {
         return obj instanceof DummyFlowValue && this.getType().equals(((DummyFlowValue)obj).getType());
      }
   }

   public int hashCode() {
      return this.getType().hashCode();
   }

   static {
      UNINITIALIZED = new DummyFlowValue(Type.VOID_TYPE);
   }
}
