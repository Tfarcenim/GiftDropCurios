package tfar.giftdropcurios;

import com.mojang.logging.LogUtils;
import net.mcreator.giftdrop.init.GiftDropModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import tfar.giftdropcurios.curio.ElfHeadbandCurio;
import tfar.giftdropcurios.curio.FestiveTophatCurio;
import tfar.giftdropcurios.curio.ReindeerAntlersCurio;
import top.theillusivec4.curios.api.CuriosApi;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(GiftDropCurios.MODID)
public class GiftDropCurios {

    public static final String MODID = "giftdropcurios";
    private static final Logger LOGGER = LogUtils.getLogger();

    public GiftDropCurios() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);

        modEventBus.addListener(Datagen::gather);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        CuriosApi.registerCurio(GiftDropModItems.ELF_HEADBAND_HELMET.get(), new ElfHeadbandCurio());
        CuriosApi.registerCurio(GiftDropModItems.FESTIVE_TOP_HAT_HELMET.get(), new FestiveTophatCurio());
        CuriosApi.registerCurio(GiftDropModItems.REINDEER_ANTLERS_HELMET.get(), new ReindeerAntlersCurio());
    }
}
