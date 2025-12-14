package tfar.giftdropcurios.curio;

import com.google.common.collect.Multimap;
import net.mcreator.giftdrop.procedures.ElfHeadbandTickProcedure;
import net.mcreator.giftdrop.procedures.FestiveTopHatTickProcedure;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.UUID;

public class FestiveTophatCurio implements ICurioItem {

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        LivingEntity entity = slotContext.entity();
        FestiveTopHatTickProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack) {
        return stack.getAttributeModifiers(EquipmentSlot.HEAD);
    }
}
