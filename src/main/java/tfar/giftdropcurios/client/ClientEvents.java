package tfar.giftdropcurios.client;

import net.mcreator.giftdrop.init.GiftDropModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import tfar.giftdropcurios.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@Mod.EventBusSubscriber(modid = GiftDropCurios.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void clientSetup(final FMLClientSetupEvent evt) {
        CuriosRendererRegistry.register(GiftDropModItems.ELF_HEADBAND_HELMET.get(), () ->
                new GiftDropCurioRenderer(() -> Models.elfHeadband, new ResourceLocation(GiftDropModItems.ELF_HEADBAND_HELMET.get().getArmorTexture(ItemStack.EMPTY, null,
                        EquipmentSlot.HEAD, "layer1"))));

        CuriosRendererRegistry.register(GiftDropModItems.FESTIVE_TOP_HAT_HELMET.get(), () ->
                new GiftDropCurioRenderer(() -> Models.festiveTophat, new ResourceLocation(GiftDropModItems.FESTIVE_TOP_HAT_HELMET.get().getArmorTexture(ItemStack.EMPTY, null,
                        EquipmentSlot.HEAD, "layer1"))));

        CuriosRendererRegistry.register(GiftDropModItems.REINDEER_ANTLERS_HELMET.get(), () ->
                new GiftDropCurioRenderer(() -> Models.reindeerAntlers, new ResourceLocation(GiftDropModItems.REINDEER_ANTLERS_HELMET.get().getArmorTexture(ItemStack.EMPTY, null,
                        EquipmentSlot.HEAD, "layer1"))));
    }

    @SubscribeEvent
    public static void modelLayers(EntityRenderersEvent.AddLayers event) {
        Models.modelEvent(event);

    }
}
