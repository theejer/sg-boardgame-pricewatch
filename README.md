# sg-boardgame-pricewatch

A small tool that aggregates Singapore board game prices from Carousell, Shopee, and Lazada. It normalizes prices and highlights best deals based on simple filters.

## Features
- Search board games and aggregate listings from multiple sources
- Normalize prices and show best deals with filters
- Lightweight React + Tailwind dashboard for quick comparisons

## Usage
Run the application with a search term and optional filters.

Example search:
```
java -jar sg-boardgame-pricewatch.jar --query "Wingspan"
```

## Filters
Filters can be applied by minimum and maximum price, and by preferred sources.

Supported options:
- --minPrice (numeric)
- --maxPrice (numeric)
- --sources (comma-separated list, e.g. carousell,shopee,lazada)

Example with filters:
```
java -jar sg-boardgame-pricewatch.jar --query "Terraforming Mars" --minPrice 50 --maxPrice 120 --sources carousell,shopee
```

## Output
The tool prints normalized listings and a best-deal summary, including basic price statistics.

## Build
Use Maven or Gradle.

Maven:
```
mvn clean package
```

Gradle:
```
gradle build
```
