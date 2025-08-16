package org.example;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;


import static junit.framework.TestCase.assertEquals;
import static org.mockito.Mockito.*;

public class GildedRoseTest {

    Item[] items;
    private GildedRose app;


    @Before
    public void init() {
        items = new Item[] { new Item("foo", 0, 0) };
        app = new GildedRose(items, new ItemUpdaterFactoryImpl());
    }

    @Test
    public void shouldInitializeItemsList() {
        assertEquals(app.getItems().size(), items.length);
    }

    @Test
    public void shouldFindItemType() {
        Item item = new Item("Sulfuras, Hand of Ragnaros", 10, 80);
        assertEquals(app.findItemType(item), ItemType.SULFURAS);
    }

    @Test
    public void shouldUpdateQuality() {
        ItemUpdaterFactory itemUpdaterFactory = Mockito.mock(ItemUpdaterFactoryImpl.class);
        app.setItemUpdaterFactory(itemUpdaterFactory);
        when(itemUpdaterFactory.getItemUpdater(any(ItemWrapper.class))).thenReturn(NormalItemUpdater.getInstance());

        app.updateQuality();

        verify(itemUpdaterFactory).getItemUpdater(app.getItems().get(0));
        verify(itemUpdaterFactory, times(app.getItems().size())).getItemUpdater(any(ItemWrapper.class));
    }

}
