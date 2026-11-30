package ir.ironman.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class SkillTreeScreen extends Screen {
 public SkillTreeScreen(){super(Component.literal("Skill Tree فارسی"));}
 @Override public void render(GuiGraphics g,int mx,int my,float partial){
  this.renderBackground(g);
  int cx=width/2,cy=height/2;
  g.fill(cx-145,cy-100,cx+145,cy+100,0xDD151923);
  g.drawCenteredString(font,"§6درخت مهارت Iron Man",cx,cy-88,0xFFFFFF);
  g.drawCenteredString(font,"§a1. انرژی پایه — باز",cx,cy-62,0xFFFFFF);
  g.drawCenteredString(font,Progress.status(1),cx,cy-40,0xFFFFFF);
  g.drawCenteredString(font,Progress.status(2),cx,cy-18,0xFFFFFF);
  g.drawCenteredString(font,Progress.status(3),cx,cy+4,0xFFFFFF);
  g.drawCenteredString(font,"§eQuest 1: "+(Progress.quest1?"§aانجام":"§cدر حال انجام"),cx,cy+32,0xFFFFFF);
  g.drawCenteredString(font,"§eQuest 2: "+(Progress.quest2?"§aانجام":"§cدر حال انجام"),cx,cy+48,0xFFFFFF);
  g.drawCenteredString(font,Progress.mark2?"§bMark 2 unlocked!":"§7برای Mark 2: چهار قدرت و هر دو Quest",cx,cy+70,0xFFFFFF);
  g.drawCenteredString(font,"ESC برای بستن",cx,cy+88,0xFFFFFF);
  super.render(g,mx,my,partial);
 }
 @Override public boolean isPauseScreen(){return false;}
}
