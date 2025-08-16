package org.example;

import org.example.items.InnItem;
import org.example.items.Item;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import java.util.List;

public class AppTest {

    private static final int DAYS = 2;

    @Test
    public void integrationTest() {
        Item[] items = new Item[] {
                new Item("+5 Dexterity Vest", 10, 20), //
                new Item("Aged Brie", 2, 0), //
                new Item("Elixir of the Mongoose", 5, 7), //
                new Item("Sulfuras, Hand of Ragnaros", 0, 80), //
                new Item("Sulfuras, Hand of Ragnaros", -1, 80),
                new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
                new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49),
                new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49),
                new Item("Backstage passes to a TAFKAL80ETC concert", 10, 13),
                new Item("Backstage passes to a TAFKAL80ETC concert", 5, 18),
                new Item("Conjured Mana Cake", 3, 6) };

        Item[] expectedItems = new Item[] {
                new Item("+5 Dexterity Vest", 8, 18), //
                new Item("Aged Brie", 0, 0), //
                new Item("Elixir of the Mongoose", 3, 5), //
                new Item("Sulfuras, Hand of Ragnaros", -1, 80), //
                new Item("Sulfuras, Hand of Ragnaros", -1, 80),
                new Item("Backstage passes to a TAFKAL80ETC concert", 13, 18),
                new Item("Backstage passes to a TAFKAL80ETC concert", 8, 47),
                new Item("Backstage passes to a TAFKAL80ETC concert", 3, 47),
                new Item("Backstage passes to a TAFKAL80ETC concert", 8, 11),
                new Item("Backstage passes to a TAFKAL80ETC concert", 3, 16),
                new Item("Conjured Mana Cake", 1, 2) };

        GildedRose app = new GildedRose(items, new ItemFactoryImpl());

        for (int i = 0; i < DAYS; i++) {
            app.updateQuality();
        }

        List<InnItem> actualItems = app.getItems();
        for (int i=0; i<actualItems.size(); i++) {
            Assertions.assertEquals(actualItems.get(i).getSaleDue(), expectedItems[i].getSaleDue());
            Assertions.assertEquals(actualItems.get(i).getQuality(), expectedItems[i].getQuality());
        }
    }
}
