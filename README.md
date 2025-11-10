# sg-boardgame-pricewatch

A small tool that aggregates Singapore board game prices from Carousell, Shopee, and Lazada. It normalizes pricing and highlights the best deals based on filters.

## Features

- Search board games and aggregate listings from multiple sources
- Normalize prices and show best deals with filters
- Lightweight React + Tailwind dashboard for quick comparisons

## Requirements

- Java 17+
- Maven or Gradle

## Build and Run

### Maven

```
./mvnw test
./mvnw package
java -jar target/sg-boardgame-pricewatch.jar
```

### Gradle

```
./gradlew test
./gradlew build
java -jar build/libs/sg-boardgame-pricewatch.jar
```

## Basic Usage

The core flow is:

1. Build a search criteria
2. Aggregate listings from sources
3. Apply price filters and select deals

Example (pseudo-code):

```
SearchCriteria criteria = new SearchCriteria("Wingspan", 2, 6);
SourceAggregator aggregator = new SourceAggregator();
List<Listing> listings = aggregator.search(criteria);

PriceFilter filter = new PriceFilter(50.0, 200.0);
DealSelector selector = new DealSelector(filter);
DealSummary summary = selector.bestDeals(listings);
```

## Notes

- Source data is mocked in this project; adapt the source clients for real API usage.
- Prices are normalized into SGD for comparisons.
