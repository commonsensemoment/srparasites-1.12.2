package com.llamalad7.mixinextras.lib.antlr.runtime.atn;

import com.llamalad7.mixinextras.lib.antlr.runtime.Recognizer;
import com.llamalad7.mixinextras.lib.antlr.runtime.RuleContext;
import com.llamalad7.mixinextras.lib.antlr.runtime.misc.MurmurHash;
import com.llamalad7.mixinextras.lib.antlr.runtime.misc.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public abstract class SemanticContext {
   public abstract boolean eval(Recognizer<?, ?> var1, RuleContext var2);

   public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
      return this;
   }

   public static SemanticContext and(SemanticContext a, SemanticContext b) {
      if (a != null && a != SemanticContext.Empty.Instance) {
         if (b != null && b != SemanticContext.Empty.Instance) {
            AND result = new AND(a, b);
            return (SemanticContext)(result.opnds.length == 1 ? result.opnds[0] : result);
         } else {
            return a;
         }
      } else {
         return b;
      }
   }

   public static SemanticContext or(SemanticContext a, SemanticContext b) {
      if (a == null) {
         return b;
      } else if (b == null) {
         return a;
      } else if (a != SemanticContext.Empty.Instance && b != SemanticContext.Empty.Instance) {
         OR result = new OR(a, b);
         return (SemanticContext)(result.opnds.length == 1 ? result.opnds[0] : result);
      } else {
         return SemanticContext.Empty.Instance;
      }
   }

   private static List<PrecedencePredicate> filterPrecedencePredicates(Collection<? extends SemanticContext> collection) {
      ArrayList<PrecedencePredicate> result = null;
      Iterator<? extends SemanticContext> iterator = collection.iterator();

      while(iterator.hasNext()) {
         SemanticContext context = (SemanticContext)iterator.next();
         if (context instanceof PrecedencePredicate) {
            if (result == null) {
               result = new ArrayList();
            }

            result.add((PrecedencePredicate)context);
            iterator.remove();
         }
      }

      if (result == null) {
         return Collections.emptyList();
      } else {
         return result;
      }
   }

   public static class Empty extends SemanticContext {
      public static final Empty Instance = new Empty();

      public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         return false;
      }
   }

   public static class Predicate extends SemanticContext {
      public final int ruleIndex;
      public final int predIndex;
      public final boolean isCtxDependent;

      protected Predicate() {
         this.ruleIndex = -1;
         this.predIndex = -1;
         this.isCtxDependent = false;
      }

      public Predicate(int ruleIndex, int predIndex, boolean isCtxDependent) {
         this.ruleIndex = ruleIndex;
         this.predIndex = predIndex;
         this.isCtxDependent = isCtxDependent;
      }

      public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         RuleContext localctx = this.isCtxDependent ? parserCallStack : null;
         return parser.sempred(localctx, this.ruleIndex, this.predIndex);
      }

      public int hashCode() {
         int hashCode = MurmurHash.initialize();
         hashCode = MurmurHash.update(hashCode, this.ruleIndex);
         hashCode = MurmurHash.update(hashCode, this.predIndex);
         hashCode = MurmurHash.update(hashCode, this.isCtxDependent ? 1 : 0);
         hashCode = MurmurHash.finish(hashCode, 3);
         return hashCode;
      }

      public boolean equals(Object obj) {
         if (!(obj instanceof Predicate)) {
            return false;
         } else if (this == obj) {
            return true;
         } else {
            Predicate p = (Predicate)obj;
            return this.ruleIndex == p.ruleIndex && this.predIndex == p.predIndex && this.isCtxDependent == p.isCtxDependent;
         }
      }

      public String toString() {
         return "{" + this.ruleIndex + ":" + this.predIndex + "}?";
      }
   }

   public static class PrecedencePredicate extends SemanticContext implements Comparable<PrecedencePredicate> {
      public final int precedence;

      protected PrecedencePredicate() {
         this.precedence = 0;
      }

      public PrecedencePredicate(int precedence) {
         this.precedence = precedence;
      }

      public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         return parser.precpred(parserCallStack, this.precedence);
      }

      public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         return parser.precpred(parserCallStack, this.precedence) ? SemanticContext.Empty.Instance : null;
      }

      public int compareTo(PrecedencePredicate o) {
         return this.precedence - o.precedence;
      }

      public int hashCode() {
         int hashCode = 1;
         hashCode = 31 * hashCode + this.precedence;
         return hashCode;
      }

      public boolean equals(Object obj) {
         if (!(obj instanceof PrecedencePredicate)) {
            return false;
         } else if (this == obj) {
            return true;
         } else {
            PrecedencePredicate other = (PrecedencePredicate)obj;
            return this.precedence == other.precedence;
         }
      }

      public String toString() {
         return "{" + this.precedence + ">=prec}?";
      }
   }

   public abstract static class Operator extends SemanticContext {
   }

   public static class AND extends Operator {
      public final SemanticContext[] opnds;

      public AND(SemanticContext a, SemanticContext b) {
         Set<SemanticContext> operands = new HashSet();
         if (a instanceof AND) {
            operands.addAll(Arrays.asList(((AND)a).opnds));
         } else {
            operands.add(a);
         }

         if (b instanceof AND) {
            operands.addAll(Arrays.asList(((AND)b).opnds));
         } else {
            operands.add(b);
         }

         List<PrecedencePredicate> precedencePredicates = SemanticContext.filterPrecedencePredicates(operands);
         if (!precedencePredicates.isEmpty()) {
            PrecedencePredicate reduced = (PrecedencePredicate)Collections.min(precedencePredicates);
            operands.add(reduced);
         }

         this.opnds = (SemanticContext[])operands.toArray(new SemanticContext[0]);
      }

      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         } else if (!(obj instanceof AND)) {
            return false;
         } else {
            AND other = (AND)obj;
            return Arrays.equals(this.opnds, other.opnds);
         }
      }

      public int hashCode() {
         return MurmurHash.hashCode(this.opnds, AND.class.hashCode());
      }

      public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         for(SemanticContext opnd : this.opnds) {
            if (!opnd.eval(parser, parserCallStack)) {
               return false;
            }
         }

         return true;
      }

      public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         boolean differs = false;
         List<SemanticContext> operands = new ArrayList();

         for(SemanticContext context : this.opnds) {
            SemanticContext evaluated = context.evalPrecedence(parser, parserCallStack);
            differs |= evaluated != context;
            if (evaluated == null) {
               return null;
            }

            if (evaluated != SemanticContext.Empty.Instance) {
               operands.add(evaluated);
            }
         }

         if (!differs) {
            return this;
         } else if (operands.isEmpty()) {
            return SemanticContext.Empty.Instance;
         } else {
            SemanticContext result = (SemanticContext)operands.get(0);

            for(int i = 1; i < operands.size(); ++i) {
               result = SemanticContext.and(result, (SemanticContext)operands.get(i));
            }

            return result;
         }
      }

      public String toString() {
         return Utils.join(Arrays.asList(this.opnds).iterator(), "&&");
      }
   }

   public static class OR extends Operator {
      public final SemanticContext[] opnds;

      public OR(SemanticContext a, SemanticContext b) {
         Set<SemanticContext> operands = new HashSet();
         if (a instanceof OR) {
            operands.addAll(Arrays.asList(((OR)a).opnds));
         } else {
            operands.add(a);
         }

         if (b instanceof OR) {
            operands.addAll(Arrays.asList(((OR)b).opnds));
         } else {
            operands.add(b);
         }

         List<PrecedencePredicate> precedencePredicates = SemanticContext.filterPrecedencePredicates(operands);
         if (!precedencePredicates.isEmpty()) {
            PrecedencePredicate reduced = (PrecedencePredicate)Collections.max(precedencePredicates);
            operands.add(reduced);
         }

         this.opnds = (SemanticContext[])operands.toArray(new SemanticContext[0]);
      }

      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         } else if (!(obj instanceof OR)) {
            return false;
         } else {
            OR other = (OR)obj;
            return Arrays.equals(this.opnds, other.opnds);
         }
      }

      public int hashCode() {
         return MurmurHash.hashCode(this.opnds, OR.class.hashCode());
      }

      public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         for(SemanticContext opnd : this.opnds) {
            if (opnd.eval(parser, parserCallStack)) {
               return true;
            }
         }

         return false;
      }

      public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
         boolean differs = false;
         List<SemanticContext> operands = new ArrayList();

         for(SemanticContext context : this.opnds) {
            SemanticContext evaluated = context.evalPrecedence(parser, parserCallStack);
            differs |= evaluated != context;
            if (evaluated == SemanticContext.Empty.Instance) {
               return SemanticContext.Empty.Instance;
            }

            if (evaluated != null) {
               operands.add(evaluated);
            }
         }

         if (!differs) {
            return this;
         } else if (operands.isEmpty()) {
            return null;
         } else {
            SemanticContext result = (SemanticContext)operands.get(0);

            for(int i = 1; i < operands.size(); ++i) {
               result = SemanticContext.or(result, (SemanticContext)operands.get(i));
            }

            return result;
         }
      }

      public String toString() {
         return Utils.join(Arrays.asList(this.opnds).iterator(), "||");
      }
   }
}
