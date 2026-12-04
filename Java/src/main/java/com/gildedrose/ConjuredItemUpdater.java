package com.gildedrose;

final class ConjuredItemUpdater extends ItemUpdater {

    private static final int CONJURED_QUALITY_DEGRADATION = 2;

    ConjuredItemUpdater(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        decreaseQuality(CONJURED_QUALITY_DEGRADATION);
    }

    @Override
    void updateQualityAfterExpiry() {
        decreaseQuality(CONJURED_QUALITY_DEGRADATION);
    }
}
