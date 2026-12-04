package com.gildedrose;

abstract class ItemUpdater {

    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;

    private final Item item;

    ItemUpdater(Item item) {
        this.item = item;
    }

    final void update() {
        updateQuality();
        updateSellIn();
        if (hasExpired()) {
            updateQualityAfterExpiry();
        }
    }

    abstract void updateQuality();

    abstract void updateQualityAfterExpiry();

    void updateSellIn() {
        item.sellIn = item.sellIn - 1;
    }

    final boolean hasExpired() {
        return item.sellIn < 0;
    }

    final int sellIn() {
        return item.sellIn;
    }

    final void increaseQuality(int amount) {
        setQuality(item.quality + amount);
    }

    final void decreaseQuality(int amount) {
        setQuality(item.quality - amount);
    }

    final void setQuality(int quality) {
        item.quality = Math.max(MIN_QUALITY, Math.min(MAX_QUALITY, quality));
    }
}
