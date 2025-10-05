package com.sg.boardgame;

import java.util.List;

public class PriceStats {
    private final double minPrice;
    private final double maxPrice;
    private final double averagePrice;

    public PriceStats(double minPrice, double maxPrice, double averagePrice) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.averagePrice = averagePrice;
    }

    public static PriceStats calculate(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return new PriceStats(0, 0, 0);
        }
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        double sum = 0;
        int count = 0;
        for (Listing listing : listings) {
            if (listing == null) {
                continue;
            }
            double price = listing.getPrice();
            min = Math.min(min, price);
            max = Math.max(max, price);
            sum += price;
            count++;
        }
        if (count == 0) {
            return new PriceStats(0, 0, 0);
        }
        return new PriceStats(min, max, sum / count);
    }

    public static PriceStats from(List<Listing> listings) {
        return calculate(listings);
    }

    public static PriceStats fromListings(List<Listing> listings) {
        return calculate(listings);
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
}
