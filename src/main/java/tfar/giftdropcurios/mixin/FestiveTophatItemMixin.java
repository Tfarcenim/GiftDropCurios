package tfar.giftdropcurios.mixin;

import net.mcreator.giftdrop.item.FestiveTopHatItem;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import tfar.giftdropcurios.ClientHooks;

import java.util.function.Consumer;

@Mixin(FestiveTopHatItem.Helmet.class)
public class FestiveTophatItemMixin {

    /**
     * @author Tfar
     * @reason Fix memory leak
     */
    @Overwrite(remap = false)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(ClientHooks.FESTIVE_TOPHAT);
    }


}
