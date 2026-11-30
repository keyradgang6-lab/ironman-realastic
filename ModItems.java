package ir.ironman.items;
import ir.ironman.IronManPersian;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public class ModItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS, IronManPersian.MODID);
 public static final RegistryObject<Item> ARC_REACTOR=ITEMS.register("arc_reactor",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> SCRAP=ITEMS.register("scrap",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> MARK1_HELMET=ITEMS.register("mark1_helmet",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> MARK1_CHEST=ITEMS.register("mark1_chest",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> MARK1_LEGS=ITEMS.register("mark1_legs",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> MARK1_BOOTS=ITEMS.register("mark1_boots",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> POWER_TOKEN=ITEMS.register("power_token",()->new Item(new Item.Properties()));
}
