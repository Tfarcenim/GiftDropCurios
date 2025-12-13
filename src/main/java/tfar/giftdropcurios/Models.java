package tfar.giftdropcurios;

import net.mcreator.giftdrop.client.model.Modelelfheadband;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraftforge.client.event.EntityRenderersEvent;

import java.util.Collections;
import java.util.Map;

public class Models {

    public static HumanoidModel<?> elfHead;

    public static void modelEvent(EntityRenderersEvent.RegisterRenderers.AddLayers event) {
        elfHead = new HumanoidModel<>(new ModelPart(Collections.emptyList(), Map.of("head",
                new Modelelfheadband<>(event.getContext().bakeLayer(Modelelfheadband.LAYER_LOCATION)).hat, "hat",
                new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(),
                        Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg",
                new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
    }
}
