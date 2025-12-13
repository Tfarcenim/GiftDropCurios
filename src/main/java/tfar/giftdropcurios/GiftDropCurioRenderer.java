package tfar.giftdropcurios;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

import java.util.function.Supplier;

public class GiftDropCurioRenderer implements ICurioRenderer {
    private final Supplier<HumanoidModel<?>> model;
    ResourceLocation texture;

    public GiftDropCurioRenderer(Supplier<HumanoidModel<?>> model, ResourceLocation texture) {
        this.model = model;
        this.texture = texture;
    }

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(ItemStack stack, SlotContext slotContext, PoseStack matrixStack, RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer, int light, float limbSwing,
                                                                          float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        this.renderArmorPiece(stack,matrixStack, renderTypeBuffer, slotContext.entity(), EquipmentSlot.HEAD, light, model.get(),renderLayerParent);
    }

    private <T extends LivingEntity, M extends EntityModel<T>>void renderArmorPiece(ItemStack itemstack,PoseStack pPoseStack, MultiBufferSource pBuffer,
                                                                                    LivingEntity pLivingEntity, EquipmentSlot pSlot, int pPackedLight,
                                                                                    HumanoidModel<?>
            pModel,RenderLayerParent<T, M> renderLayerParent) {
        Item item = itemstack.getItem();
        if (item instanceof ArmorItem armoritem) {
            if (armoritem.getEquipmentSlot() == pSlot) {
             //   renderLayerParent.getModel().copyPropertiesTo((EntityModel<T>) pModel);
                boolean flag = false;
                this.renderModel(pPoseStack, pBuffer, pPackedLight, armoritem, pModel, flag, 1.0F, 1.0F, 1.0F);

                if (itemstack.hasFoil()) {
                   // this.renderGlint(pPoseStack, pBuffer, pPackedLight, model);
                }

            }
        }
    }

    private void renderModel(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, ArmorItem pArmorItem, net.minecraft.client.model.Model pModel, boolean pWithGlint, float pRed, float pGreen, float pBlue) {
        VertexConsumer vertexconsumer = pBuffer.getBuffer(RenderType.armorCutoutNoCull(texture));
        pModel.renderToBuffer(pPoseStack, vertexconsumer, pPackedLight, OverlayTexture.NO_OVERLAY, pRed, pGreen, pBlue, 1.0F);
    }
}
