package com.llamalad7.mixinextras.expression.impl.ast.expressions;

import com.llamalad7.mixinextras.expression.impl.ExpressionSource;
import com.llamalad7.mixinextras.expression.impl.flow.FlowContext;
import com.llamalad7.mixinextras.expression.impl.flow.FlowValue;
import com.llamalad7.mixinextras.expression.impl.point.ExpressionContext;
import com.llamalad7.mixinextras.expression.impl.utils.ComparisonInfo;
import com.llamalad7.mixinextras.expression.impl.utils.ComplexComparisonInfo;
import com.llamalad7.mixinextras.expression.impl.utils.ExpressionASMUtils;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;

public class ComparisonExpression extends Expression {
   public final Expression left;
   public final Operator operator;
   public final Expression right;

   public ComparisonExpression(ExpressionSource src, Expression left, Operator operator, Expression right) {
      super(src);
      this.left = left;
      this.operator = operator;
      this.right = right;
   }

   protected boolean matchesImpl(FlowValue node, ExpressionContext ctx) {
      return this.operator.matches(node, ctx) && this.inputsMatch(node, ctx, new Expression[]{this.left, this.right});
   }

   public void capture(FlowValue node, ExpressionContext ctx) {
      ctx.decorate(node.getInsn(), "mixinextras_simpleExpressionType", Type.BOOLEAN_TYPE);
      super.capture(node, ctx);
   }

   public static enum Operator implements Opcodes {
      EQ(165, 159, 166, 160, 149, 151, 150, 152),
      NE(166, 160, 165, 159, 149, 151, 150, 152),
      LT(0, 161, 0, 162, 150, 152),
      LE(0, 164, 0, 163, 150, 152),
      GT(0, 163, 0, 164, 149, 151),
      GE(0, 162, 0, 161, 149, 151);

      private static final int WITH_ZERO_OFFSET = 6;
      private final int directObject;
      private final int directInt;
      private final int invertedObject;
      private final int invertedInt;
      private final int fcmp1;
      private final int dcmp1;
      private final int fcmp2;
      private final int dcmp2;

      private Operator(int directObject, int directInt, int invertedObject, int invertedInt, int fcmp1, int dcmp1, int fcmp2, int dcmp2) {
         this.directObject = directObject;
         this.directInt = directInt;
         this.invertedObject = invertedObject;
         this.invertedInt = invertedInt;
         this.fcmp1 = fcmp1;
         this.dcmp1 = dcmp1;
         this.fcmp2 = fcmp2;
         this.dcmp2 = dcmp2;
      }

      private Operator(int directObject, int directInt, int invertedObject, int invertedInt, int fcmp, int dcmp) {
         this(directObject, directInt, invertedObject, invertedInt, fcmp, dcmp, fcmp, dcmp);
      }

      public boolean matches(FlowValue node, ExpressionContext ctx) {
         AbstractInsnNode insn = node.getInsn();
         int opcode = insn.getOpcode();
         if (node.inputCount() != 2) {
            return false;
         } else {
            boolean isComplex = false;
            Type input;
            if (opcode != this.directObject && opcode != this.invertedObject) {
               if (opcode != this.directInt && opcode != this.invertedInt) {
                  if (opcode == 148) {
                     input = Type.LONG_TYPE;
                     isComplex = true;
                  } else if (opcode != this.fcmp1 && opcode != this.fcmp2) {
                     if (opcode != this.dcmp1 && opcode != this.dcmp2) {
                        return false;
                     }

                     input = Type.DOUBLE_TYPE;
                     isComplex = true;
                  } else {
                     input = Type.FLOAT_TYPE;
                     isComplex = true;
                  }
               } else {
                  input = ExpressionASMUtils.getCommonIntType((FlowContext)null, node.getInput(0).getType(), node.getInput(1).getType());
               }
            } else {
               input = ExpressionASMUtils.OBJECT_TYPE;
            }

            ComparisonInfo info;
            if (isComplex) {
               int zeroDirect = this.directInt - 6;
               int zeroInverted = this.invertedInt - 6;
               FlowValue jumpNode = (FlowValue)node.getDecoration("complexComparisonJump");
               JumpInsnNode jump = (JumpInsnNode)jumpNode.getInsn();
               if (jump == null || jump.getOpcode() != zeroDirect && jump.getOpcode() != zeroInverted) {
                  return false;
               }

               info = new ComplexComparisonInfo(opcode, node, input, jumpNode, jump.getOpcode() == zeroDirect);
            } else {
               info = new ComparisonInfo(opcode, node, input, opcode == this.directObject || opcode == this.directInt);
            }

            info.attach((k, v) -> ctx.decorate(insn, k, v), (k, v) -> ctx.decorateInjectorSpecific(insn, k, v));
            return true;
         }
      }

      // $FF: synthetic method
      private static Operator[] $values() {
         return new Operator[]{EQ, NE, LT, LE, GT, GE};
      }
   }
}
