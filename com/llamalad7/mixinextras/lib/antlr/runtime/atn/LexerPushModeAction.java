package com.llamalad7.mixinextras.lib.antlr.runtime.atn;

import com.llamalad7.mixinextras.lib.antlr.runtime.Lexer;
import com.llamalad7.mixinextras.lib.antlr.runtime.misc.MurmurHash;

public final class LexerPushModeAction implements LexerAction {
   private final int mode;

   public LexerPushModeAction(int mode) {
      this.mode = mode;
   }

   public LexerActionType getActionType() {
      return LexerActionType.PUSH_MODE;
   }

   public boolean isPositionDependent() {
      return false;
   }

   public void execute(Lexer lexer) {
      lexer.pushMode(this.mode);
   }

   public int hashCode() {
      int hash = MurmurHash.initialize();
      hash = MurmurHash.update(hash, this.getActionType().ordinal());
      hash = MurmurHash.update(hash, this.mode);
      return MurmurHash.finish(hash, 2);
   }

   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else if (!(obj instanceof LexerPushModeAction)) {
         return false;
      } else {
         return this.mode == ((LexerPushModeAction)obj).mode;
      }
   }

   public String toString() {
      return String.format("pushMode(%d)", this.mode);
   }
}
