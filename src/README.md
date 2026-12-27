# SWYNEX – Model Stock Entities

## Project
A Java 17 model for a fictional warehouse-management practice dataset. It models item identity, stock movements and a per-SKU/per-warehouse net movement balance.

## Contents
- `src/main/java/com/swynex/warehouse/Item.java` – immutable SKU identity.
- `StockMovement.java` – immutable movement ID and validated movement data.
- `WarehouseStock.java` – applies inbound/outbound movements to a balance.
- `Main.java` – reads the supplied CSV and writes a stock summary.
- `ValidationChecks.java` – three executable validation checks.
- `docs/class-diagram.puml` – PlantUML class diagram source.
- `data/` – unchanged supplied input files.
- `output/stock-summary.csv` – generated output.
- `evidence/validation-results.csv` – expected/observed validation record.

## Run (Java 17+)
From the repository root:

```bash
javac -d out src/main/java/com/swynex/warehouse/*.java
java -cp out com.swynex.warehouse.Main
java -cp out com.swynex.warehouse.ValidationChecks
```

Optional input/output paths:
```bash
java -cp out com.swynex.warehouse.Main data/practice-data.csv output/stock-summary.csv
```

## Data workflow
The original practice CSV is preserved under `data/`. The program validates and parses it, then writes a separate derived summary under `output/`. The mock JSON is retained as supplied reference input; the CSV is the execution input for this implementation.

## Validation
See `evidence/validation-results.csv` and `evidence/validation-log.txt`. The checks cover normal input, an empty input file, and rejection of a zero-quantity movement.

## Limitations
This is a simulated educational model, not a production warehouse system. The supplied records contain movements but no opening balances or item master details. Therefore the summary is the net total of recorded movements, not a guaranteed physical available-stock count. Negative net totals are retained rather than silently corrected. No supplier, purchase order, location/bin, batch, expiry, reservation or concurrency model is included because those fields were not supplied.
