package com.sg.boardgame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PriceStats {
    private final double minPrice;
    private final double maxPrice;
    private final double averagePrice;
    private final double medianPrice;

    public PriceStats(double minPrice, double maxPrice, double averagePrice, double medianPrice) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.averagePrice = averagePrice;
        this.medianPrice = medianPrice;
    }

    public static PriceStats fromListings(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return new PriceStats(0, 0, 0, 0);
        }
        double min = Double.MAX_VALUE;
        double max = 0;
        double sum = 0;
        List<Double> prices = new ArrayList<>();
        for (Listing listing : listings) {
            double price = listing.getPrice();
            prices.add(price);
            min = Math.min(min, price);
            max = Math.max(max, price);
            sum += price;
        }
        Collections.sort(prices);
        double median;
        int size = prices.size();
        if (size % 2 == 0) {
            median = (prices.get(size / 2 - 1) + prices.get(size / 2)) / 2;
        } else {
            median = prices.get(size / 2);
        }
        return new PriceStats(min, max, sum / listings.size(), median);
    }

    public double getMinPrice() {
        return minPrice;
    }

    public double getMaxPrice() {
        return maxPrice;
    }

    public double getAveragePrice() {
        return averagePrice;
    }

    public double getMedianPrice() {
        return medianPrice;
    }
}
