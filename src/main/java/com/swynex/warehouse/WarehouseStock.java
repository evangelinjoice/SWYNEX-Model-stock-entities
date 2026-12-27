package com.swynex.warehouse;

/** Stock balance for one SKU at one warehouse. */
public final class WarehouseStock {
    private final String sku;
    private final String warehouse;
    private int quantityOnHand;

    public WarehouseStock(String sku, String warehouse) {
        if (sku == null || sku.isBlank() || warehouse == null || warehouse.isBlank())
            throw new IllegalArgumentException("sku and warehouse are required");
        this.sku = sku;
        this.warehouse = warehouse;
        this.quantityOnHand = 0;
    }

    public void apply(StockMovement movement) {
        if (!sku.equals(movement.getSku()) || !warehouse.equals(movement.getWarehouse()))
            throw new IllegalArgumentException("movement does not belong to this SKU/warehouse balance");
        int delta = movement.getDirection() == StockMovement.Direction.IN
                ? movement.getQuantity() : -movement.getQuantity();
        quantityOnHand += delta;
    }

    public String getSku() { return sku; }
    public String getWarehouse() { return warehouse; }
    public int getQuantityOnHand() { return quantityOnHand; }
}
