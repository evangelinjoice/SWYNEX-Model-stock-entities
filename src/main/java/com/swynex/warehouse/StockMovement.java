package com.swynex.warehouse;

/** Immutable movement identity and validated movement attributes. */
public final class StockMovement {
    public enum Direction { IN, OUT }

    private final String movementId;
    private final String sku;
    private final Direction direction;
    private final int quantity;
    private final String warehouse;

    public StockMovement(String movementId, String sku, Direction direction, int quantity, String warehouse) {
        if (movementId == null || movementId.isBlank()) throw new IllegalArgumentException("movement_id is required");
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku is required");
        if (direction == null) throw new IllegalArgumentException("direction must be in or out");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be greater than zero");
        if (warehouse == null || warehouse.isBlank()) throw new IllegalArgumentException("warehouse is required");
        this.movementId = movementId;
        this.sku = sku;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = warehouse;
    }

    public String getMovementId() { return movementId; }
    public String getSku() { return sku; }
    public Direction getDirection() { return direction; }
    public int getQuantity() { return quantity; }
    public String getWarehouse() { return warehouse; }
}
