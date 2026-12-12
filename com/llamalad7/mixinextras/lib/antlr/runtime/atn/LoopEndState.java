package com.llamalad7.mixinextras.lib.antlr.runtime.atn;

public final class LoopEndState extends ATNState {
   public ATNState loopBackState;

   public int getStateType() {
      return 12;
   }
}
