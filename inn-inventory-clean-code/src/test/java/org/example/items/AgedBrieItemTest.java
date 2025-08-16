package org.example.items;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class AgedBrieItemTest {

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Aged Brie", 10, 20, 9, 21),
                Arguments.of("Aged Brie", 10, 50, 9, 50),
                Arguments.of("Aged Brie", -1, 20, -1, 21)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void shouldUpdateItem(final String name, final int saleDue, final int quality, int expectedSellDue, int expectedQuality) {
        AgedBrieItem agedBrieItem = new AgedBrieItem(new Item(name, saleDue, quality));

        agedBrieItem.updateItem();

        Assertions.assertEquals(expectedSellDue, agedBrieItem.saleDue);
        Assertions.assertEquals(expectedQuality, agedBrieItem.quality);
    }
}
