sg-boardgame-pricewatch
A small tool that aggregates Singapore board game prices from Carousell, Shopee, and Lazada for quick comparisons.

Installation
- Maven: mvn clean package
- Gradle: ./gradlew build

Usage
- Maven jar: java -jar target/sg-boardgame-pricewatch-0.1.0.jar "Catan" --max=60 --source=Carousell
- Gradle run: ./gradlew run --args="Catan --max=60"
