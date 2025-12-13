package tfar.giftdropcurios;

import net.mcreator.giftdrop.client.model.Modelelfheadband;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.Collections;
import java.util.Map;

public class ClientHooks {

    public static final ElfHeadband<?> ELF_HEADBAND = new ElfHeadband<>();

    public static class ElfHeadband<T extends LivingEntity> implements IClientItemExtensions {
        public final HumanoidModel<T> armorModel = new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of("head",
                new Modelelfheadband<>(Minecraft.getInstance().getEntityModels().bakeLayer(Modelelfheadband.LAYER_LOCATION)).hat, "hat",
                new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(),
                        Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg",
                new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
        @Override
        public HumanoidModel<T> getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
                    armorModel.crouching = living.isShiftKeyDown();
                    armorModel.riding = defaultModel.riding;
                    armorModel.young = living.isBaby();
                    return armorModel;
                }
            };

}
