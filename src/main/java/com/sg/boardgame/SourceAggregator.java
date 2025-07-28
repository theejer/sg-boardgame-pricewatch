package com.sg.boardgame;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SourceAggregator {
    public List<Listing> aggregate(String query) {
        return aggregate(query, SearchCriteria.any());
    }

    public List<Listing> aggregate(String query, SearchCriteria criteria) {
        Set<String> sources = criteria.getSources();
        List<Listing> results = new ArrayList<>();

        if (sources.contains("Carousell")) {
            results.addAll(fetchCarousell(query));
        }
        if (sources.contains("Shopee")) {
            results.addAll(fetchShopee(query));
        }
        if (sources.contains("Lazada")) {
            results.addAll(fetchLazada(query));
        }

        return filterByPrice(results, criteria.getMinPrice(), criteria.getMaxPrice());
    }

    private List<Listing> filterByPrice(List<Listing> listings, double minPrice, double maxPrice) {
        return listings.stream()
                .filter(listing -> listing.getPrice() >= minPrice)
                .filter(listing -> maxPrice <= 0 || listing.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    private List<Listing> fetchCarousell(String query) {
        List<Listing> listings = new ArrayList<>();
        listings.add(new Listing(query + " Standard Set", 55.0, "Carousell", "https://carousell.sg/p/" + slugify(query)));
        return listings;
    }

    private List<Listing> fetchShopee(String query) {
        List<Listing> listings = new ArrayList<>();
        listings.add(new Listing(query + " Deluxe", 68.0, "Shopee", "https://shopee.sg/search?keyword=" + slugify(query)));
        return listings;
    }

    private List<Listing> fetchLazada(String query) {
        List<Listing> listings = new ArrayList<>();
        listings.add(new Listing(query + " Starter", 49.0, "Lazada", "https://www.lazada.sg/catalog/?q=" + slugify(query)));
        return listings;
    }

    private String slugify(String text) {
        return text.toLowerCase().replace(" ", "-");
    }
}
