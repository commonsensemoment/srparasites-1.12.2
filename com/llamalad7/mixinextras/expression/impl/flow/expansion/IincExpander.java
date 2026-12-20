package com.llamalad7.mixinextras.expression.impl.flow.expansion;

import com.llamalad7.mixinextras.expression.impl.flow.FlowValue;
import com.llamalad7.mixinextras.expression.impl.flow.postprocessing.FlowPostProcessor;
import com.llamalad7.mixinextras.expression.impl.utils.ExpressionASMUtils;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.spongepowered.asm.mixin.injection.struct.InjectionNodes;
import org.spongepowered.asm.mixin.injection.struct.Target;

public class IincExpander extends InsnExpander {
   public void process(FlowValue node, FlowPostProcessor.OutputSink sink) {
      if (node.getInsn().getOpcode() == 132) {
         IincInsnNode iinc = (IincInsnNode)node.getInsn();
         FlowValue load = new FlowValue(Type.INT_TYPE, new VarInsnNode(21, iinc.var), new FlowValue[0]);
         this.registerComponent(load, IincExpander.Component.LOAD, iinc);
         FlowValue cst = new FlowValue(Type.INT_TYPE, ExpressionASMUtils.pushInt(iinc.incr), new FlowValue[0]);
         this.registerComponent(cst, IincExpander.Component.CST, iinc);
         FlowValue add = new FlowValue(Type.INT_TYPE, new InsnNode(96), new FlowValue[]{load, cst});
         this.registerComponent(add, IincExpander.Component.ADD, iinc);
         node.setInsn(new VarInsnNode(54, iinc.var));
         node.setParents(add);
         this.registerComponent(node, IincExpander.Component.STORE, iinc);
         sink.registerFlow(load, cst, add);
      }
   }

   public void expand(Target target, InjectionNodes.InjectionNode node, InsnExpander.Expansion expansion) {
      IincInsnNode iinc = (IincInsnNode)node.getCurrentTarget();
      MethodNode var10000 = target.method;
      var10000.maxStack += 2;
      this.expandInsn(target, node, new AbstractInsnNode[]{expansion.registerInsn(IincExpander.Component.LOAD, new VarInsnNode(21, iinc.var)), expansion.registerInsn(IincExpander.Component.CST, ExpressionASMUtils.pushInt(iinc.incr)), expansion.registerInsn(IincExpander.Component.ADD, new InsnNode(96)), expansion.registerInsn(IincExpander.Component.STORE, new VarInsnNode(54, iinc.var))});
   }

   private static enum Component implements InsnExpander.InsnComponent {
      LOAD,
      CST,
      ADD,
      STORE;

      // $FF: synthetic method
      private static Component[] $values() {
         return new Component[]{LOAD, CST, ADD, STORE};
      }
   }
}
