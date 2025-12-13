package com.sg.boardgame;

import java.util.List;
import java.util.Objects;

public class DealSummary {
    private final String query;
    private final List<Listing> listings;
    private final PriceStats stats;

    public DealSummary(String query, List<Listing> listings, PriceStats stats) {
        this.query = Objects.requireNonNull(query, "query");
        this.listings = Objects.requireNonNull(listings, "listings");
        this.stats = stats;
    }

    public String getQuery() {
        return query;
    }

    public List<Listing> getListings() {
        return listings;
    }

    public PriceStats getStats() {
        return stats;
    }

    public int getListingCount() {
        return listings.size();
    }

    public String formatSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Query: ").append(query);
        sb.append(" | Listings: ").append(getListingCount());
        if (stats != null && getListingCount() > 0) {
            sb.append(" | Best: ").append(formatPrice(stats.getMinPrice()));
            sb.append(" | Avg: ").append(formatPrice(stats.getAveragePrice()));
            sb.append(" | Max: ").append(formatPrice(stats.getMaxPrice()));
        }
        return sb.toString();
    }

    private String formatPrice(double value) {
        return String.format("S$%.2f", value);
    }

    @Override
    public String toString() {
        return formatSummary();
    }
}
