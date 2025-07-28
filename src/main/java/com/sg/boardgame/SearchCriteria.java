package com.sg.boardgame;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SearchCriteria {
    private final double minPrice;
    private final double maxPrice;
    private final Set<String> sources;

    public SearchCriteria(double minPrice, double maxPrice, Set<String> sources) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.sources = sources == null ? new HashSet<>() : new HashSet<>(sources);
    }

    public static SearchCriteria any() {
        return new SearchCriteria(0, 0, new HashSet<>(Arrays.asList("Carousell", "Shopee", "Lazada")));
    }

    public double getMinPrice() {
        return minPrice;
    }

    public double getMaxPrice() {
        return maxPrice;
    }

    public Set<String> getSources() {
        return sources;
    }
}
