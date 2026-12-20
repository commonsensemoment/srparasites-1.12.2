package com.llamalad7.mixinextras.expression.impl.ast.expressions;

import com.llamalad7.mixinextras.expression.impl.ExpressionSource;
import com.llamalad7.mixinextras.expression.impl.flow.FlowValue;
import com.llamalad7.mixinextras.expression.impl.flow.postprocessing.StringConcatInfo;
import com.llamalad7.mixinextras.expression.impl.point.ExpressionContext;
import com.llamalad7.mixinextras.expression.impl.utils.ExpressionUtil;
import org.objectweb.asm.tree.AbstractInsnNode;

public class BinaryExpression extends SimpleExpression {
   public final Expression left;
   public final Operator operator;
   public final Expression right;

   public BinaryExpression(ExpressionSource src, Expression left, Operator operator, Expression right) {
      super(src);
      this.left = left;
      this.operator = operator;
      this.right = right;
   }

   protected boolean matchesImpl(FlowValue node, ExpressionContext ctx) {
      if (this.operator.matches(node.getInsn()) && this.inputsMatch(node, ctx, new Expression[]{this.left, this.right})) {
         return true;
      } else {
         StringConcatInfo concat = (StringConcatInfo)node.getDecoration("stringConcatInfo");
         if (this.operator == BinaryExpression.Operator.PLUS && concat != null) {
            ctx.reportPartialMatch(node, this);
            if (node == concat.toStringCall) {
               node = node.getInput(0);
            }

            if (!this.right.matches(node.getInput(1), ctx)) {
               return false;
            } else if (concat.isFirstConcat) {
               return this.left.matches(concat.initialComponent, ctx);
            } else {
               Expression innerLeft = ExpressionUtil.skipCapturesDown(this.left);
               if (innerLeft instanceof WildcardExpression) {
                  if (this.left instanceof CapturingExpression) {
                     this.checkSupportsStringConcat(ctx.type);
                     ctx.decorateInjectorSpecific(node.getInput(0).getInsn(), "mixinextras_isStringConcatExpression", true);
                  }

                  return this.left.matches(node.getInput(0), ctx);
               } else {
                  return innerLeft instanceof BinaryExpression && ((BinaryExpression)innerLeft).operator == BinaryExpression.Operator.PLUS ? this.left.matches(node.getInput(0), ctx) : false;
               }
            }
         } else {
            return false;
         }
      }
   }

   public void capture(FlowValue node, ExpressionContext ctx) {
      StringConcatInfo concat = (StringConcatInfo)node.getDecoration("stringConcatInfo");
      if (concat == null) {
         super.capture(node, ctx);
      } else {
         this.checkSupportsStringConcat(ctx.type);
         if (concat.isBuilder) {
            ctx.decorateInjectorSpecific(node.getInsn(), "mixinextras_isStringConcatExpression", true);
         }

         super.capture(node, ctx);
      }
   }

   private void checkSupportsStringConcat(ExpressionContext.Type type) {
      switch (type) {
         case SLICE:
         case INJECT:
         case MODIFY_VARIABLE:
            return;
         case MODIFY_EXPRESSION_VALUE:
            return;
         default:
            throw new UnsupportedOperationException(String.format("Expression context type %s does not support string concat!", type));
      }
   }

   public static enum Operator {
      MULT(new int[]{104, 105, 106, 107}),
      DIV(new int[]{108, 109, 110, 111}),
      MOD(new int[]{112, 113, 114, 115}),
      PLUS(new int[]{96, 97, 98, 99}),
      MINUS(new int[]{100, 101, 102, 103}),
      SHL(new int[]{120, 121}),
      SHR(new int[]{122, 123}),
      USHR(new int[]{124, 125}),
      BITWISE_AND(new int[]{126, 127}),
      BITWISE_XOR(new int[]{130, 131}),
      BITWISE_OR(new int[]{128, 129});

      private final int[] opcodes;

      private Operator(int... opcodes) {
         this.opcodes = opcodes;
      }

      public boolean matches(AbstractInsnNode insn) {
         for(int opcode : this.opcodes) {
            if (opcode == insn.getOpcode()) {
               return true;
            }
         }

         return false;
      }

      // $FF: synthetic method
      private static Operator[] $values() {
         return new Operator[]{MULT, DIV, MOD, PLUS, MINUS, SHL, SHR, USHR, BITWISE_AND, BITWISE_XOR, BITWISE_OR};
      }
   }
}
