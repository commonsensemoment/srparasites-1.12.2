package com.llamalad7.mixinextras.lib.antlr.runtime.atn;

public final class RuleTransition extends Transition {
   public final int ruleIndex;
   public final int precedence;
   public ATNState followState;

   public RuleTransition(RuleStartState ruleStart, int ruleIndex, int precedence, ATNState followState) {
      super(ruleStart);
      this.ruleIndex = ruleIndex;
      this.precedence = precedence;
      this.followState = followState;
   }

   public int getSerializationType() {
      return 3;
   }

   public boolean isEpsilon() {
      return true;
   }

   public boolean matches(int symbol, int minVocabSymbol, int maxVocabSymbol) {
      return false;
   }
}
