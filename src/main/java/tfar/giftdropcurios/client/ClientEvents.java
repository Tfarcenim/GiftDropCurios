package tfar.giftdropcurios.client;

import net.mcreator.giftdrop.init.GiftDropModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import tfar.giftdropcurios.ClientHooks;
import tfar.giftdropcurios.GiftDropCurioRenderer;
import tfar.giftdropcurios.GiftDropCurios;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import tfar.giftdropcurios.CuriosItems;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@Mod.EventBusSubscriber(modid = GiftDropCurios.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void clientSetup(final FMLClientSetupEvent evt) {

        CuriosRendererRegistry.register(GiftDropModItems.ELF_HEADBAND_HELMET.get(),() ->
                new GiftDropCurioRenderer<>(ClientHooks.ELF_HEADBAND.armorModel,new ResourceLocation(GiftDropModItems.ELF_HEADBAND_HELMET.get().getArmorTexture(ItemStack.EMPTY,null,
                        EquipmentSlot.HEAD,"layer1"))));

        for (ArmorItem vanityArmorItem : CuriosItems.ALL_ITEMS) {
            //CuriosRendererRegistry.register(vanityArmorItem, () -> new GiftDropCurioRenderer(vanityArmorItem));
        }
    }

    public static GeoArmorRenderer<?> getRenderer(Item item) {
        ItemStack stack = item.getDefaultInstance();
        if (IClientItemExtensions.of(stack).getHumanoidArmorModel(null, stack, null, null) instanceof GeoArmorRenderer<?> armorRenderer)
            return armorRenderer;
        return null;
    }
}
