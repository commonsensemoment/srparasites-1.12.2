package com.dhanantry.scapeandrunparasites.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;

public class GuiSRPConfigEdit extends GuiScreen {
   private final GuiSRPConfigView parent;
   private final SRPConfigList.Entry entry;
   private GuiTextField field;
   private static final int BTN_CANCEL = 0;
   private static final int BTN_APPLY = 1;

   public GuiSRPConfigEdit(GuiSRPConfigView parent, SRPConfigList.Entry entry) {
      this.parent = parent;
      this.entry = entry;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      int cx = this.field_146294_l / 2;
      this.field = new GuiTextField(7001, this.field_146289_q, cx - 140, 70, 280, 20);
      this.field.func_146203_f(256);
      this.field.func_146180_a(this.entry.value == null ? "" : this.entry.value);
      this.field.func_146195_b(true);
      this.field_146292_n.add(new GuiButton(0, cx - 140, this.field_146295_m - 28, 138, 20, I18n.func_135052_a("gui.cancel", new Object[0])));
      this.field_146292_n.add(new GuiButton(1, cx + 2, this.field_146295_m - 28, 138, 20, I18n.func_135052_a("gui.srparasites.config.apply", new Object[0])));
   }

   protected void func_146284_a(GuiButton button) throws IOException {
      if (button.field_146127_k == 0) {
         this.field_146297_k.func_147108_a(this.parent);
      } else {
         if (button.field_146127_k == 1) {
            String newVal = this.field.func_146179_b();
            this.parent.applyEditedValue(this.entry, newVal);
            this.field_146297_k.func_147108_a(this.parent);
         }

      }
   }

   protected void func_73869_a(char typedChar, int keyCode) throws IOException {
      if (this.field == null || !this.field.func_146201_a(typedChar, keyCode)) {
         super.func_73869_a(typedChar, keyCode);
      }
   }

   protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      super.func_73864_a(mouseX, mouseY, mouseButton);
      if (this.field != null) {
         this.field.func_146192_a(mouseX, mouseY, mouseButton);
      }

   }

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      this.func_146276_q_();
      this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.srparasites.config.edit.title", new Object[0]), this.field_146294_l / 2, 20, 16777215);
      this.func_73731_b(this.field_146289_q, I18n.func_135052_a("gui.srparasites.config.edit.key", new Object[]{this.entry.category, this.entry.key}), this.field_146294_l / 2 - 140, 44, 11184810);
      if (this.field != null) {
         this.field.func_146194_f();
         this.field.func_146178_a();
      }

      this.func_73731_b(this.field_146289_q, I18n.func_135052_a("gui.srparasites.config.edit.todo", new Object[0]), this.field_146294_l / 2 - 140, 98, 8947848);
      super.func_73863_a(mouseX, mouseY, partialTicks);
   }

   public boolean func_73868_f() {
      return false;
   }
}
