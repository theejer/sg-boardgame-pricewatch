package com.sg.boardgame;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Objects;

public class PriceStats {
    private final double min;
    private final double max;
    private final double average;
    private final long count;

    public PriceStats(double min, double max, double average, long count) {
        this.min = min;
        this.max = max;
        this.average = average;
        this.count = count;
    }

    public static PriceStats calculate(List<Listing> listings) {
        return fromListings(listings);
    }

    public static PriceStats fromListings(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return new PriceStats(0, 0, 0, 0);
        }
        DoubleSummaryStatistics stats = listings.stream()
                .filter(Objects::nonNull)
                .mapToDouble(Listing::getPrice)
                .summaryStatistics();
        return new PriceStats(stats.getMin(), stats.getMax(), stats.getAverage(), stats.getCount());
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public double getAverage() {
        return average;
    }

    public long getCount() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public String toString() {
        return "PriceStats{min=" + format(min) + ", max=" + format(max) + ", average=" + format(average) + ", count=" + count + "}";
    }

    private String format(double value) {
        return String.format("%.2f", value);
    }
}
