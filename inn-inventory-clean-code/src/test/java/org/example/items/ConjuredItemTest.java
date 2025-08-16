package org.example.items;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class ConjuredItemTest {

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Conjured Mana Cake", 10, 20, 9, 18),
                Arguments.of("Conjured Mana Cake", 10, 1, 9, 0),
                Arguments.of("Conjured Mana Cake", -1, 20, -1, 18)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void shouldUpdateItem(final String name, final int saleDue, final int quality, int expectedSellDue, int expectedQuality) {
        ConjuredItem conjuredItem = new ConjuredItem(new Item(name, saleDue, quality));

        conjuredItem.updateItem();

        Assertions.assertEquals(expectedSellDue, conjuredItem.saleDue);
        Assertions.assertEquals(expectedQuality, conjuredItem.quality);
    }
}
