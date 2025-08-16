package org.example;

public class ItemWrapper {
    private Item item;
    private ItemType itemType;

    ItemWrapper(Item item, ItemType itemType) {
        this.item = item;
        this.itemType = itemType;
    }

    public Item getItem() {
        return this.item;
    }

    public ItemType getItemType() {
        return this.itemType;
    }

    void updateQuality(int quality) {
        item.setQuality(quality);
    }

    public String showItem() {
        return "{ " + this.item.getName() + ", " + this.item.getSaleDue() + ", " + this.item.getQuality() + "}";
    }
}
