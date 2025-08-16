package org.example.items;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class SulfurasItemTest {

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Sulfuras, Hand of Ragnaros", 10, 20, -1, 80),
                Arguments.of("Sulfuras, Hand of Ragnaros", -1, 50, -1, 80),
                Arguments.of("Sulfuras, Hand of Ragnaros", -1, 100, -1, 80)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void shouldUpdateItem(final String name, final int saleDue, final int quality, int expectedSellDue, int expectedQuality) {
        SulfurasItem sulfurasItem = new SulfurasItem(new Item(name, saleDue, quality));

        sulfurasItem.updateItem();

        Assertions.assertEquals(expectedSellDue, sulfurasItem.saleDue);
        Assertions.assertEquals(expectedQuality, sulfurasItem.quality);
    }
}
