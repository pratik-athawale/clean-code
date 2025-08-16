package org.example.items;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class BackstagePassItemTest {

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 30, 20, 29, 21),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 30, 50, 29, 50),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 10, 20, 9, 22),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 10, 50, 9, 50),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 5, 20, 4, 23),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 5, 50, 4, 50),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 1, 30, 0, 33),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", 0, 30, -1, 0),
                Arguments.of("Backstage passes to a TAFKAL80ETC concert", -1, 20, -1, 0)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void shouldUpdateItem(final String name, final int saleDue, final int quality, int expectedSellDue, int expectedQuality) {
        BackstagePassItem backstagePassItem = new BackstagePassItem(new Item(name, saleDue, quality));

        backstagePassItem.updateItem();

        Assertions.assertEquals(expectedSellDue, backstagePassItem.saleDue);
        Assertions.assertEquals(expectedQuality, backstagePassItem.quality);
    }
}

