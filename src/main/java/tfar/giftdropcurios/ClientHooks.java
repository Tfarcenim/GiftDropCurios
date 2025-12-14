package tfar.giftdropcurios;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Supplier;

public class ClientHooks {

    public static final HeadPiece ELF_HEADBAND = new HeadPiece(() -> Models.elfHeadband);
    public static final HeadPiece FESTIVE_TOPHAT = new HeadPiece(() -> Models.festiveTophat);
    public static final HeadPiece REINDEER_ANTLERS = new HeadPiece(() -> Models.reindeerAntlers);



    public static class HeadPiece implements IClientItemExtensions {

        private final Supplier<HumanoidModel<?>> model;

        HeadPiece(Supplier<HumanoidModel<?>> model) {
            this.model = model;
        }

        @Override
        public HumanoidModel<?> getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
            HumanoidModel<?> armorModel = model.get();
            armorModel.crouching = living.isShiftKeyDown();
            armorModel.riding = defaultModel.riding;
            armorModel.young = living.isBaby();
            return armorModel;
        }
    }
}
