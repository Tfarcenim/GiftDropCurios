package tfar.giftdropcurios.mixin;

import net.mcreator.giftdrop.client.model.Modelelfheadband;
import net.mcreator.giftdrop.item.ElfHeadbandItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import tfar.giftdropcurios.ClientHooks;

import java.util.Collections;
import java.util.Map;
import java.util.function.Consumer;

@Mixin(ElfHeadbandItem.Helmet.class)
public class ElfHeadbandItemMixin {

    /**
     * @author Tfar
     * @reason Fix memory leak
     */
    @Overwrite(remap = false)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(ClientHooks.ELF_HEADBAND);
    }


}
