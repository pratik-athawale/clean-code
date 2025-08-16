package org.example;

import org.example.items.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;


public class ItemFactoryImplTest {
    private final ItemFactoryImpl itemFactory = new ItemFactoryImpl();

    public static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(new Item("Aged_Brie", 10, 10), AgedBrieItem.class),
                Arguments.of(new Item("Sulfuras", 10, 10), SulfurasItem.class),
                Arguments.of(new Item("Backstage_Passes", 10, 10), BackstagePassItem.class),
                Arguments.of(new Item("Conjured", 10, 10), ConjuredItem.class),
                Arguments.of(new Item("Normal", 10, 10), NormalItem.class)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    public <T> void shouldGetCorrectInnItem(Item item, Class<T> clazz) {
        assertTrue(clazz.isInstance(itemFactory.getInnItem(item)));
    }
}
