package org.example;

import org.example.items.InnItem;
import org.example.items.Item;

public interface ItemFactory {
    InnItem getInnItem(Item item);
}
