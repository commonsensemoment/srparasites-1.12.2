package com.llamalad7.mixinextras.lib.antlr.runtime.tree;

import com.llamalad7.mixinextras.lib.antlr.runtime.RuleContext;
import com.llamalad7.mixinextras.lib.antlr.runtime.Token;

public class TerminalNodeImpl implements TerminalNode {
   public Token symbol;
   public ParseTree parent;

   public TerminalNodeImpl(Token symbol) {
      this.symbol = symbol;
   }

   public Token getSymbol() {
      return this.symbol;
   }

   public void setParent(RuleContext parent) {
      this.parent = parent;
   }

   public String getText() {
      return this.symbol.getText();
   }

   public String toString() {
      return this.symbol.getType() == -1 ? "<EOF>" : this.symbol.getText();
   }
}
