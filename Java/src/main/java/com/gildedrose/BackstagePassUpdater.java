package com.gildedrose;

final class BackstagePassUpdater extends ItemUpdater {

    private static final int QUALITY_GAIN = 1;
    private static final int TEN_DAYS_THRESHOLD = 10;
    private static final int FIVE_DAYS_THRESHOLD = 5;
    private static final int EXPIRED_QUALITY = 0;

    BackstagePassUpdater(Item item) {
        super(item);
    }

    @Override
    void updateQuality() {
        increaseQuality(QUALITY_GAIN);
        if (sellIn() <= TEN_DAYS_THRESHOLD) {
            increaseQuality(QUALITY_GAIN);
        }
        if (sellIn() <= FIVE_DAYS_THRESHOLD) {
            increaseQuality(QUALITY_GAIN);
        }
    }

    @Override
    void updateQualityAfterExpiry() {
        setQuality(EXPIRED_QUALITY);
    }
}
