package com.gildedrose.service;

import com.gildedrose.Item;
import com.gildedrose.constant.GildedRoseConstants;

public class GildedRoseService {

    // ----- Constructors ----- //
    private GildedRoseService(){
        // Empty
    }

    // ----- Public methods ----- //

    /**
     * Evaluate the new sellIn value.
     * Should be decreased by 1 except for legendary stuff
     * @param item the current item
     * @return the new value
     */
    public static int calculateNewSellIn(Item item) {
        return isLegendary(item) ? item.sellIn
            : item.sellIn - GildedRoseConstants.DAILY_SELL_IN_DECREASE.value;
    }

    /**
     * Evaluate the new quality regarding stuff category$
     * See the gildedRoseRequirement.md for more details
     * @param item the current item
     * @param newSellIn the new value of sellIn
     * @return the new quality value
     */
    public static int calculateNewQuality(Item item, int newSellIn){
        int newQuality;
        if (isLegendary(item)){
            // Do not change the quality of legendary item !!
            return item.quality;
        }

        if (isAgedBrie(item)){
            // The Oldest, the better !
            newQuality = newSellIn < 0 ? applyQualityChange(item, GildedRoseConstants.EXPIRED_QUALITY_CHANGE.value)
                : applyQualityChange(item, GildedRoseConstants.BASE_QUALITY_CHANGE.value);
        } else if (isBackstagePass(item)) {
            // Raise the quality until the concert date, then 0 when the concert is done
            if (newSellIn < 0){
                newQuality = 0;
            } else if (newSellIn < GildedRoseConstants.BACKSTAGE_TRIPLE_GAIN_THRESHOLD.value) {
                newQuality = applyQualityChange(item, GildedRoseConstants.TRIPLE_QUALITY_CHANGE.value) ;
            } else if (newSellIn < GildedRoseConstants.BACKSTAGE_DOUBLE_GAIN_THRESHOLD.value) {
                newQuality = applyQualityChange(item, GildedRoseConstants.EXPIRED_QUALITY_CHANGE.value);
            } else {
                newQuality = applyQualityChange(item, GildedRoseConstants.BASE_QUALITY_CHANGE.value) ;
            }
        } else {
            // The quality is going down, twice if passed
            newQuality = newSellIn < 0 ? applyQualityChange(item, -GildedRoseConstants.EXPIRED_QUALITY_CHANGE.value)
                : applyQualityChange(item, -GildedRoseConstants.BASE_QUALITY_CHANGE.value);
        }

        return newQuality > GildedRoseConstants.MAX_QUALITY.value ? GildedRoseConstants.MAX_QUALITY.value
            : Math.max(newQuality, GildedRoseConstants.MIN_QUALITY.value);
    }

    /**
     * Check for legendary item
     * @param item the current item
     * @return true if legendary stuff
     */
    public static boolean isLegendary(Item item){
        return item.name.contains("Sulfuras");
    }

    /**
     * Check for Age Brie item
     * @param item the current item
     * @return true if age brie stuff
     */
    public static boolean isAgedBrie(Item item){
        return item.name.contains("Aged Brie");
    }

    /**
     * Check for Backstage pass item
     * @param item the current item
     * @return true if the stuff is a backstage pass
     */
    public static boolean isBackstagePass(Item item){
        return item.name.contains("Backstage passes");
    }

    /**
     * Check for Conjured item
     * @param item the current item
     * @return true if conjured stuff
     */
    public static boolean isConjured(Item item) {
        return item.name.contains("Conjured");
    }

    // ----- Private methods ----- //

    private static int applyQualityChange(Item item, int qualityChangeValue){
        int multiplier = isConjured(item) ? 2 : 1;
        return item.quality + multiplier * qualityChangeValue;
    }

    // ----- Overridden methods ----- //
}
