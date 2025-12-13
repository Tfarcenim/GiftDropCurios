package tfar.giftdropcurios;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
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
        CuriosItems.HEAD_ITEMS.forEach(vanityArmorItem -> CuriosApi.registerCurio(vanityArmorItem,new GiftDropCurio()));
    }
}
