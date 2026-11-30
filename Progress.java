package ir.ironman.client;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
public class Progress {
 public static boolean p1=true,p2=false,p3=false,p4=false,quest1=false,quest2=false,mark2=false;
 private static int ticks=0;
 public static void tick(Player p){
  if(p==null)return;
  ticks++;
  if(ticks%20!=0)return;
  int iron=count(p,Items.IRON_INGOT), copper=count(p,Items.COPPER_INGOT), coal=count(p,Items.COAL), redstone=count(p,Items.REDSTONE);
  p2|=iron>=8; p3|=copper>=8; p4|=coal>=12;
  quest1=iron>=16 && coal>=8;
  quest2=copper>=16 && redstone>=8;
  if(unlockedCount()>=4 && quest1 && quest2) mark2=true;
 }
 private static int count(Player p,net.minecraft.world.item.Item item){
  int n=0; for(var s:p.getInventory().items) if(s.is(item))n+=s.getCount(); return n;
 }
 public static int unlockedCount(){return (p1?1:0)+(p2?1:0)+(p3?1:0)+(p4?1:0);}
 public static int markLevel(){return mark2?2:1;}
 public static String questText(){return (quest1?"§a✓":"§e□")+" جمع‌آوری آهن و زغال  |  "+(quest2?"§a✓":"§e□")+" مس و ردستون";}
 public static String status(int i){return switch(i){case 0->"§aباز: انرژی پایه";case 1->p2?"§aباز: سپر":"§cقفل: ۸ آهن";case 2->p3?"§aباز: اسکن":"§cقفل: ۸ مس";default->p4?"§aباز: تقویت":"§cقفل: ۱۲ زغال";};}
}
