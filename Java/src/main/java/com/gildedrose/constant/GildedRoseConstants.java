package com.gildedrose.constant;

public enum GildedRoseConstants {

    MAX_QUALITY(50),
    MIN_QUALITY(0),
    BASE_QUALITY_CHANGE(1),
    EXPIRED_QUALITY_CHANGE(2),
    TRIPLE_QUALITY_CHANGE(3),
    DAILY_SELL_IN_DECREASE(1),
    BACKSTAGE_TRIPLE_GAIN_THRESHOLD(5),
    BACKSTAGE_DOUBLE_GAIN_THRESHOLD(10);

    public final int value;

    private GildedRoseConstants(int value){
        this.value = value;
    }
}
