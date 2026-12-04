package com.gildedrose;

final class NormalItemUpdater extends ItemUpdater {

    private static final int NORMAL_QUALITY_DEGRADATION = 1;

    NormalItemUpdater(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        decreaseQuality(NORMAL_QUALITY_DEGRADATION);
    }

    @Override
    void updateQualityAfterExpiry() {
        decreaseQuality(NORMAL_QUALITY_DEGRADATION);
    }
}
