package ir.ironman.client;
import ir.ironman.IronManPersian;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid=IronManPersian.MODID,value=Dist.CLIENT)
public class ClientEvents {
 @SubscribeEvent public static void tick(TickEvent.ClientTickEvent e){
  if(e.phase!=TickEvent.Phase.END)return;
  Minecraft mc=Minecraft.getInstance();
  if(mc.player==null)return;
  while(ClientSetup.SKILL_KEY.consumeClick()) mc.setScreen(new SkillTreeScreen());
  Progress.tick(mc.player);
 }
 @Mod.EventBusSubscriber(modid=IronManPersian.MODID,bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
 public static class OverlayReg {
  @SubscribeEvent public static void register(RegisterGuiOverlaysEvent e){
   e.registerAbove(VanillaGuiOverlay.PLAYER_HEALTH.id(),"quest_hud",(gui,gg,partial,w,h)->render(gg,w,h));
  }
 }
 private static void render(GuiGraphics g,int w,int h){
  Minecraft mc=Minecraft.getInstance(); if(mc.player==null)return;
  g.drawString(mc.font,Component.literal("§6مأموریت‌ها"),w-112,8,0xFFFFFF,false);
  g.drawString(mc.font,Component.literal(Progress.questText()),w-112,20,0xFFFFFF,false);
  g.drawString(mc.font,Component.literal("§bقدرت: "+Progress.unlockedCount()+"/4"),8,h-42,0xFFFFFF,false);
  g.drawString(mc.font,Component.literal("§eMark: "+Progress.markLevel()+"  |  K: Skill Tree"),8,h-30,0xFFFFFF,false);
 }
}
