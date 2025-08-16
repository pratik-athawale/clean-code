package org.example.items;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class NormalItemTest {

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("+5 Dexterity Vest", 10, 20, 9, 19),
                Arguments.of("+5 Dexterity Vest", 10, 0, 9, 0),
                Arguments.of("+5 Dexterity Vest", -1, 20, -1, 19)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void shouldUpdateItem(final String name, final int saleDue, final int quality, int expectedSellDue, int expectedQuality) {
        NormalItem normalItem = new NormalItem(new Item(name, saleDue, quality));

        normalItem.updateItem();

        Assertions.assertEquals(expectedSellDue, normalItem.saleDue);
        Assertions.assertEquals(expectedQuality, normalItem.quality);
    }
}
