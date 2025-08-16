package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static junit.framework.TestCase.assertEquals;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ItemUpdaterTest2 {

    private ItemUpdater itemUpdater = new ItemUpdater();

    public static final List<String> itemTypes = Arrays.asList("Aged_Brie", "Sulfuras", "Backstage_passes", "Conjured");


    private static Stream<Arguments> testData(){
        return Stream.of(
                Arguments.of("Aged Brie", 10, 20, ItemType.AGED_BRIE, 9, 21), //
                Arguments.of("Sulfuras, Hand of Ragnaros", 10, 20, ItemType.SULFURAS, 9, 20), //
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 0, 20, ItemType.BACKSTAGE_PASSES, -1, 0),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 5, 10,  ItemType.BACKSTAGE_PASSES, 4, 13),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 10, 48, ItemType.BACKSTAGE_PASSES, 9, 50),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 10, 49, ItemType.BACKSTAGE_PASSES, 9, 50),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 17, 30, ItemType.BACKSTAGE_PASSES, 16, 31),
                Arguments.of("Conjured Mana Cake", 10, 20, ItemType.CONJURED, 9, 18),
                Arguments.of("Other Item", 10, 20, ItemType.NORMAL, 9, 19)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void shouldUpdateGivenItem(String itemName, int saleDue, int quality, ItemType itemType, int expectedSellDue, int expectedQuality) {
        Item item = new Item(itemName, saleDue, quality);
        ItemWrapper itemWrapper = new ItemWrapper(item, itemType);

        itemUpdater.updateItem(itemWrapper);

        Item updated = itemWrapper.getItem();
        assertEquals(expectedSellDue, updated.getSaleDue());
        assertEquals(expectedQuality, updated.getQuality());
    }

}

