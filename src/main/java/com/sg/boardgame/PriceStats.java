package com.sg.boardgame;

import java.util.List;

public class PriceStats {
    private final double minPrice;
    private final double maxPrice;
    private final double averagePrice;
    private final int count;

    public PriceStats(double minPrice, double maxPrice, double averagePrice, int count) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.averagePrice = averagePrice;
        this.count = count;
    }

    public static PriceStats fromListings(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return new PriceStats(0, 0, 0, 0);
        }
        double min = Double.MAX_VALUE;
        double max = 0;
        double sum = 0;
        for (Listing listing : listings) {
            double price = listing.getPrice();
            min = Math.min(min, price);
            max = Math.max(max, price);
            sum += price;
        }
        double avg = sum / listings.size();
        return new PriceStats(min, max, avg, listings.size());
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

    public int getCount() {
        return count;
    }
}
