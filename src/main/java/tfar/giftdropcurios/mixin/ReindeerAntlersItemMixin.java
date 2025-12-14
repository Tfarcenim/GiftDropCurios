package tfar.giftdropcurios.mixin;

import net.mcreator.giftdrop.item.FestiveTopHatItem;
import net.mcreator.giftdrop.item.ReindeerAntlersItem;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import tfar.giftdropcurios.ClientHooks;

import java.util.function.Consumer;

@Mixin(ReindeerAntlersItem.Helmet.class)
public class ReindeerAntlersItemMixin {

    /**
     * @author Tfar
     * @reason Fix memory leak
     */
    @Overwrite(remap = false)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(ClientHooks.REINDEER_ANTLERS);
    }


}
