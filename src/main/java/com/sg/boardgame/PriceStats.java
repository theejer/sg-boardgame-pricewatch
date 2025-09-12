package com.sg.boardgame;

import java.lang.reflect.Method;
import java.util.List;

public class PriceStats {
    private final double minPrice;
    private final double maxPrice;
    private final double averagePrice;
    private final int count;

    private PriceStats(double minPrice, double maxPrice, double averagePrice, int count) {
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
        int count = 0;
        for (Listing listing : listings) {
            double price = extractPrice(listing);
            min = Math.min(min, price);
            max = Math.max(max, price);
            sum += price;
            count++;
        }
        if (min == Double.MAX_VALUE) {
            min = 0;
        }
        double avg = count == 0 ? 0 : sum / count;
        return new PriceStats(min, max, avg, count);
    }

    private static double extractPrice(Listing listing) {
        if (listing == null) {
            return 0;
        }
        try {
            Method method = listing.getClass().getMethod("getPrice");
            Object value = method.invoke(listing);
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            }
        } catch (Exception ignored) {
        }
        try {
            Method method = listing.getClass().getMethod("price");
            Object value = method.invoke(listing);
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            }
        } catch (Exception ignored) {
        }
        try {
            Method method = listing.getClass().getMethod("getNormalizedPrice");
            Object value = method.invoke(listing);
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            }
        } catch (Exception ignored) {
        }
        return 0;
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

    @Override
    public String toString() {
        if (count == 0) {
            return "No listings";
        }
        return String.format("Count: %d, Min: $%.2f, Avg: $%.2f, Max: $%.2f", count, minPrice, averagePrice, maxPrice);
    }
}
