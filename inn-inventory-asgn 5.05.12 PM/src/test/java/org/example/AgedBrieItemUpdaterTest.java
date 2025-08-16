package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class AgedBrieItemUpdaterTest {

    private final AgedBrieItemUpdater agedBrieItemUpdater = AgedBrieItemUpdater.getInstance();

    private static Stream<Arguments> testItems() {
        return Stream.of(
                Arguments.of("Aged Brie", 10, 20, 9, 21),
                Arguments.of("Aged Brie", 10, 50, 9, 50),
                Arguments.of("Aged Brie", -1, 20, -1, 21)
        );
    }

    @ParameterizedTest
    @MethodSource("testItems")
    public void shouldUpdateItem(String itemName, int saleDue, int quality, int expectedSellDue, int expectedQuality) {
        Item item = new Item(itemName, saleDue, quality);
        ItemWrapper itemWrapper = new ItemWrapper(item, ItemType.AGED_BRIE);

        agedBrieItemUpdater.updateItem(itemWrapper);

        Item updated = itemWrapper.getItem();
        Assertions.assertEquals(expectedSellDue, updated.getSaleDue());
        Assertions.assertEquals(expectedQuality, updated.getQuality());
    }
}
