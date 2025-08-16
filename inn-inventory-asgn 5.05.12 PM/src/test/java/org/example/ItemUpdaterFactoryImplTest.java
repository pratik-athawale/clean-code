package org.example;

import org.junit.Assert;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class ItemUpdaterFactoryImplTest {

    private final ItemUpdaterFactoryImpl itemUpdaterFactory = new ItemUpdaterFactoryImpl();

    private static Stream<Arguments> testItems() {
        return Stream.of(
                Arguments.of(new ItemWrapper(null, ItemType.AGED_BRIE), AgedBrieItemUpdater.getInstance()),
                Arguments.of(new ItemWrapper(null, ItemType.SULFURAS), SulfurasItemUpdater.getInstance()),
                Arguments.of(new ItemWrapper(null, ItemType.BACKSTAGE_PASSES), BackstagePassItemUpdater.getInstance()),
                Arguments.of(new ItemWrapper(null, ItemType.CONJURED), ConjuredItemUpdater.getInstance()),
                Arguments.of(new ItemWrapper(null, ItemType.NORMAL), NormalItemUpdater.getInstance())
        );
    }

    @ParameterizedTest
    @MethodSource("testItems")
    public void shouldReturnCorrectItemUpdater(ItemWrapper itemWrapper, SingleItemUpdater expectedItemUpdater) {
        SingleItemUpdater actualItemUpdater = itemUpdaterFactory.getItemUpdater(itemWrapper);
        Assert.assertEquals(expectedItemUpdater, actualItemUpdater);
    }
}
