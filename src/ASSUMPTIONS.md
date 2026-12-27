# Assumptions and decisions

1. The supplied practice CSV is the authoritative execution input and is preserved unchanged.
2. Field names are kept exactly: `movement_id`, `sku`, `direction`, `quantity`, `warehouse`.
3. `movement_id` and `sku` are text identifiers; leading zeros and prefixes are preserved.
4. `direction` accepts only `in` and `out` (case-insensitive on input).
5. `quantity` is a positive whole-number count. Zero and negative quantities are rejected.
6. `movement_id` must be unique within one input file.
7. `warehouse` and `sku` are required nonblank identifiers.
8. Item SKU and movement ID are immutable after object construction (`final` fields, no setters).
9. An inbound movement adds quantity; an outbound movement subtracts quantity.
10. No opening stock is supplied. The generated quantity is therefore a net movement total, not an absolute physical stock count. Negative totals are possible and are not hidden.
11. No missing values are filled or inferred. A row with missing/invalid required values is rejected with a row-specific error.
12. No supplier, product description, price, reorder threshold or bin location is invented because those fields are absent from the supplied dictionary.

## Limitations
The CSV reader is intentionally small and supports the supplied simple comma-separated format; it is not a full RFC 4180 parser. The project does not connect to a database, real warehouse, external account or production service. Mock JSON is retained as supplied reference data; the CSV is used for the repeatable execution workflow.
