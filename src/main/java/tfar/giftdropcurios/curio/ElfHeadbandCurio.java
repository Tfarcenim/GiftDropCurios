package tfar.giftdropcurios.curio;

import net.mcreator.giftdrop.procedures.ElfHeadbandTickProcedure;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class ElfHeadbandCurio implements ICurioItem {

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        ElfHeadbandTickProcedure.execute(slotContext.entity());
    }
}
