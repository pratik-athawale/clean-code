package org.example;

import org.example.items.AgedBrieItem;
import org.example.items.InnItem;
import org.example.items.Item;
import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseTest {

    private GildedRose app;
    private ItemFactory itemFactory;


    @Test
    void shouldUpdateQuality() {
        Item item = new Item("aged brie", 10, 10);
        itemFactory = Mockito.mock(ItemFactory.class);
        AgedBrieItem mockAgedBrieItem = Mockito.mock(AgedBrieItem.class);
        Mockito.when(itemFactory.getInnItem(Mockito.any(Item.class))).thenReturn(mockAgedBrieItem);
        app = new GildedRose(new Item[]{item}, itemFactory);

        app.updateQuality();

        Mockito.verify(mockAgedBrieItem).updateItem();
    }
}
