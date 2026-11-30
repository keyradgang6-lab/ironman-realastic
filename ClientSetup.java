package ir.ironman.client;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid="ironmanpersian",bus=Mod.EventBusSubscriber.Bus.MOD,value=net.minecraftforge.api.distmarker.Dist.CLIENT)
public class ClientSetup {
 public static final net.minecraft.client.KeyMapping SKILL_KEY=new net.minecraft.client.KeyMapping("key.ironmanpersian.skilltree", net.minecraft.client.KeyMapping.Category.MISC, org.lwjgl.glfw.GLFW.GLFW_KEY_K);
 @SubscribeEvent public static void registerKeys(RegisterKeyMappingsEvent e){e.register(SKILL_KEY);}
}
