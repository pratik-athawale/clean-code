package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class ConjuredItemUpdaterTest {

    private final ConjuredItemUpdater conjuredItemUpdater = ConjuredItemUpdater.getInstance();

    private static Stream<Arguments> testItems() {
        return Stream.of(
                Arguments.of("Conjured Mana Cake", 10, 20, 9, 18),
                Arguments.of("Conjured Mana Cake", 10, 1, 9, 0),
                Arguments.of("Conjured Mana Cake", -1, 20, -1, 18)
        );
    }

    @ParameterizedTest
    @MethodSource("testItems")
    public void shouldUpdateItem(String itemName, int saleDue, int quality, int expectedSellDue, int expectedQuality) {
        Item item = new Item(itemName, saleDue, quality);
        ItemWrapper itemWrapper = new ItemWrapper(item, ItemType.CONJURED);

        conjuredItemUpdater.updateItem(itemWrapper);

        Item updated = itemWrapper.getItem();
        Assertions.assertEquals(expectedSellDue, updated.getSaleDue());
        Assertions.assertEquals(expectedQuality, updated.getQuality());
    }
}
