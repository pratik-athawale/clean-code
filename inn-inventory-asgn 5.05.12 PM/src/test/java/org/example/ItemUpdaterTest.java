package org.example;

import org.junit.Before;
import org.junit.Test;
//import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static junit.framework.TestCase.assertEquals;
//import static org.mockito.Mockito.verify;

@Deprecated
public class ItemUpdaterTest {

    private ItemUpdater itemUpdater;

    @Before
    public void init() {
        itemUpdater = new ItemUpdater();
    }

    @Test
    public void shouldUpdateItem() {
//        ItemUpdater itemUpdater = Mockito.spy(new ItemUpdater());

        ItemWrapper itemWrapper = new ItemWrapper(new Item("Aged Brie", 1, 1), ItemType.AGED_BRIE);
        itemUpdater.updateItem(itemWrapper);

//        verify(itemUpdater).updateAgedBrie(itemWrapper);
    }

    @Test
    public void shouldUpdateAgedBrieItem() {
        ItemWrapper itemWrapper = new ItemWrapper(new Item("Aged Brie", 10, 20), ItemType.AGED_BRIE);

        itemUpdater.updateAgedBrie(itemWrapper);

        Item item = itemWrapper.getItem();
        assertEquals(item.getSaleDue(), 9);
        assertEquals(item.getQuality(), 21);
    }

    @Test
    public void shouldUpdateSulfuras() {
        ItemWrapper itemWrapper = new ItemWrapper(new Item("Sulfuras", 10, 20), ItemType.SULFURAS);

        itemUpdater.updateSulfuras(itemWrapper);

        Item item = itemWrapper.getItem();
        assertEquals(item.getQuality(), 20);
    }

    @Test
    public void shouldUpdateBackstagePass() {
        ItemWrapper itemWrapper = new ItemWrapper(new Item("Backstage passes", 0, 20), ItemType.BACKSTAGE_PASSES);
        Item item = itemWrapper.getItem();

        itemUpdater.updateBackstagePass(itemWrapper);
        assertEquals(item.getQuality(), 0);

        item.setSaleDue(5);
        item.setQuality(10);
        itemUpdater.updateBackstagePass(itemWrapper);
        assertEquals(13, item.getQuality());

        item.setSaleDue(10);
        item.setQuality(48);
        itemUpdater.updateBackstagePass(itemWrapper);
        assertEquals(50, item.getQuality());

        item.setSaleDue(10);
        item.setQuality(49);
        itemUpdater.updateBackstagePass(itemWrapper);
        assertEquals(50, item.getQuality());

        item.setSaleDue(17);
        item.setQuality(30);
        itemUpdater.updateBackstagePass(itemWrapper);
        assertEquals(31, item.getQuality());
    }

    @Test
    public void shouldUpdateConjured() {
        ItemWrapper itemWrapper = new ItemWrapper(new Item("Conjured Mana Cake", 10, 20), ItemType.CONJURED);

        itemUpdater.updateConjured(itemWrapper);

        Item item = itemWrapper.getItem();
        assertEquals(9, item.getSaleDue());
        assertEquals(18, item.getQuality());
    }

    @Test
    public void shouldUpdateNormal() {
        ItemWrapper itemWrapper = new ItemWrapper(new Item("+5 Dexterity Vest", 10, 20), ItemType.NORMAL);

        itemUpdater.updateNormalItem(itemWrapper);

        Item item = itemWrapper.getItem();
        assertEquals(9, item.getSaleDue());
        assertEquals(19, item.getQuality());
    }
}
