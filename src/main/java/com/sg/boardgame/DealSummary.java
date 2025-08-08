package com.sg.boardgame;

import java.util.List;

public class DealSummary {
    private final double minPrice;
    private final double maxPrice;
    private final double averagePrice;
    private final int totalListings;

    public DealSummary(double minPrice, double maxPrice, double averagePrice, int totalListings) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.averagePrice = averagePrice;
        this.totalListings = totalListings;
    }

    public static DealSummary fromListings(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return new DealSummary(0, 0, 0, 0);
        }
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        double total = 0;
        for (Listing listing : listings) {
            double price = listing.getPrice();
            if (price < min) {
                min = price;
            }
            if (price > max) {
                max = price;
            }
            total += price;
        }
        double avg = total / listings.size();
        return new DealSummary(min, max, avg, listings.size());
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

    public int getTotalListings() {
        return totalListings;
    }
}