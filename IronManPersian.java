package ir.ironman;
import ir.ironman.client.ClientSetup;
import ir.ironman.items.ModItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
@Mod(IronManPersian.MODID)
public class IronManPersian {
 public static final String MODID="ironmanpersian";
 public IronManPersian(){
  IEventBus bus=FMLJavaModLoadingContext.get().getModEventBus();
  ModItems.ITEMS.register(bus);
  bus.addListener(ClientSetup::registerKeys);
 }
}
