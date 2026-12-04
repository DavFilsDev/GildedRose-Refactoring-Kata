package com.gildedrose;

final class ItemUpdaterFactory {

    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String CONJURED_PREFIX = "Conjured";

    private ItemUpdaterFactory() {
    }

    static ItemUpdater forItem(Item item) {
        if (AGED_BRIE.equals(item.name)) {
            return new AgedBrieUpdater(item);
        }
        if (SULFURAS.equals(item.name)) {
            return new SulfurasUpdater(item);
        }
        if (BACKSTAGE_PASS.equals(item.name)) {
            return new BackstagePassUpdater(item);
        }
        if (item.name.startsWith(CONJURED_PREFIX)) {
            return new ConjuredItemUpdater(item);
        }
        return new NormalItemUpdater(item);
    }
}
