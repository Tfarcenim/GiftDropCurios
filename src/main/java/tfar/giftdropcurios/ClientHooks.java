package tfar.giftdropcurios;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class ClientHooks {

    public static final ElfHeadband ELF_HEADBAND = new ElfHeadband();

    public static class ElfHeadband implements IClientItemExtensions {
        @Override
        public HumanoidModel<?> getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
            HumanoidModel<?> armorModel = Models.elfHead;
            armorModel.crouching = living.isShiftKeyDown();
            armorModel.riding = defaultModel.riding;
            armorModel.young = living.isBaby();
            return armorModel;
        }
    }
}
