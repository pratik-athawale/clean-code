package org.example;

import org.example.items.InnItem;
import org.example.items.Item;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GildedRose {
    List<InnItem> items;
    ItemFactory itemFactory;

    public GildedRose(Item[] itemArray, final ItemFactory itemFactory) {
        items = Arrays.stream(itemArray).map(itemFactory::getInnItem).collect(Collectors.toList());
    }

    public void updateQuality() {
        items.forEach(InnItem::updateItem);
    }

    public List<InnItem> getItems() {
        return this.items;
    }
}
