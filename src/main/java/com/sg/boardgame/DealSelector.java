package com.sg.boardgame;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DealSelector {
    public List<Listing> selectBestDeals(List<Listing> listings) {
        return selectBestDeals(listings, 5);
    }

    public List<Listing> selectBestDeals(List<Listing> listings, int limit) {
        if (listings == null || listings.isEmpty()) {
            return new ArrayList<>();
        }
        List<Listing> sorted = new ArrayList<>(listings);
        sorted.sort(Comparator.comparingDouble(Listing::getPrice).thenComparing(Listing::getTitle));
        if (limit <= 0 || limit >= sorted.size()) {
            return sorted;
        }
        return new ArrayList<>(sorted.subList(0, limit));
    }

    public DealSummary summarize(List<Listing> listings) {
        return DealSummary.fromListings(listings);
    }
}