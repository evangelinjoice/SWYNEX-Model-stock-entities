package com.swynex.warehouse;

/** An item is identified by an immutable SKU. */
public final class Item {
    private final String sku;

    public Item(String sku) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku is required");
        this.sku = sku;
    }

    public String getSku() { return sku; }
}
