package com.sg.boardgame;

import java.util.List;

public class App {
    public static void main(String[] args) {
        String query = args.length > 0 ? String.join(" ", args) : "Catan";
        SourceAggregator aggregator = new SourceAggregator();
        List<Listing> listings = aggregator.search(query);
        PriceFilter filter = new PriceFilter();
        List<Listing> filtered = filter.filterByMaxPrice(listings, 85.0);
        for (Listing listing : filtered) {
            System.out.println(listing);
        }
    }
}
