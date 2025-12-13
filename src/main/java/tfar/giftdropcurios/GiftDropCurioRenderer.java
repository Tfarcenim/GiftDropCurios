package tfar.giftdropcurios;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class GiftDropCurioRenderer<T extends LivingEntity,M extends HumanoidModel<T>> implements ICurioRenderer.ModelRender<M> {
    private final M model;
    ResourceLocation texture;

    public GiftDropCurioRenderer(M model,ResourceLocation texture) {
        this.model = model;
        this.texture = texture;
    }

    @Override
    public M getModel(ItemStack stack, SlotContext slotContext) {
        return model;
    }

    @Override
    public ResourceLocation getModelTexture(ItemStack stack, SlotContext slotContext) {
        return texture;
    }
}
