package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SulfurasItemUpdaterTest {

    private final SulfurasItemUpdater sulfurasItemUpdater = SulfurasItemUpdater.getInstance();

    private static Stream<Arguments> testItems() {
        return Stream.of(
                Arguments.of("Sulfuras, Hand of Ragnaros", 10, 20, -1, 80),
                Arguments.of("Sulfuras, Hand of Ragnaros", -1, 50, -1, 80),
                Arguments.of("Sulfuras, Hand of Ragnaros", -1, 100, -1, 80)
        );
    }

    @ParameterizedTest
    @MethodSource("testItems")
    public void shouldUpdateItem(String itemName, int saleDue, int quality, int expectedSellDue, int expectedQuality) {
        Item item = new Item(itemName, saleDue, quality);
        ItemWrapper itemWrapper = new ItemWrapper(item, ItemType.SULFURAS);

        sulfurasItemUpdater.updateItem(itemWrapper);

        Item updated = itemWrapper.getItem();
        Assertions.assertEquals(expectedSellDue, updated.getSaleDue());
        Assertions.assertEquals(expectedQuality, updated.getQuality());
    }
}
