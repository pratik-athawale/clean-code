package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class NormalItemUpdaterTest {

    private final NormalItemUpdater normalItemUpdater = NormalItemUpdater.getInstance();

    private static Stream<Arguments> testItems() {
        return Stream.of(
                Arguments.of("+5 Dexterity Vest", 10, 20, 9, 19),
                Arguments.of("+5 Dexterity Vest", 10, 0, 9, 0),
                Arguments.of("+5 Dexterity Vest", -1, 20, -1, 19)
        );
    }

    @ParameterizedTest
    @MethodSource("testItems")
    public void shouldUpdateItem(String itemName, int saleDue, int quality, int expectedSellDue, int expectedQuality) {
        Item item = new Item(itemName, saleDue, quality);
        ItemWrapper itemWrapper = new ItemWrapper(item, ItemType.NORMAL);

        normalItemUpdater.updateItem(itemWrapper);

        Item updated = itemWrapper.getItem();
        Assertions.assertEquals(expectedSellDue, updated.getSaleDue());
        Assertions.assertEquals(expectedQuality, updated.getQuality());
    }
}

