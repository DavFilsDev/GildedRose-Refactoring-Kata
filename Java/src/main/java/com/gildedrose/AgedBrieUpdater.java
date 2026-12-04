package com.gildedrose;

final class AgedBrieUpdater extends ItemUpdater {

    private static final int AGED_BRIE_QUALITY_GAIN = 1;

    AgedBrieUpdater(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        increaseQuality(AGED_BRIE_QUALITY_GAIN);
    }

    @Override
    void updateQualityAfterExpiry() {
        increaseQuality(AGED_BRIE_QUALITY_GAIN);
    }
}
