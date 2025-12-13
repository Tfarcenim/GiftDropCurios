package tfar.giftdropcurios;

import net.mcreator.giftdrop.init.GiftDropModItems;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class CuriosItems {

    public static final List<ArmorItem> HEAD_ITEMS = List.of((ArmorItem)GiftDropModItems.ELF_HEADBAND_HELMET.get());

    public static final List<ArmorItem> ALL_ITEMS = Stream.of(HEAD_ITEMS).flatMap(Collection::stream).toList();

}
