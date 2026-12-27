package com.swynex.warehouse;

import java.nio.file.*;
import java.util.*;

public class ValidationChecks {
    public static void main(String[] args) throws Exception {
        int passed = 0;
        // T01: normal supplied dataset
        var normal = Main.readCsv(Path.of("data/practice-data.csv"));
        boolean t1 = normal.size() == 24 && normal.stream().map(StockMovement::getMovementId).distinct().count() == 24;
        System.out.println("T01 normal input: expected 24 unique movements; observed " + normal.size()
                + " movements, " + normal.stream().map(StockMovement::getMovementId).distinct().count() + " unique IDs; " + (t1 ? "PASS" : "FAIL"));
        if (t1) passed++;

        // T02: empty input file
        Path empty = Path.of("output/empty-input.csv");
        Files.createDirectories(empty.toAbsolutePath().getParent());
        Files.writeString(empty, "movement_id,sku,direction,quantity,warehouse\n");
        boolean t2 = Main.readCsv(empty).isEmpty();
        System.out.println("T02 empty input: expected 0 movements; observed " + Main.readCsv(empty).size() + "; " + (t2 ? "PASS" : "FAIL"));
        if (t2) passed++;

        // T03: constraint violation, quantity must be positive
        boolean rejected = false;
        try {
            new StockMovement("MOVEMENT-BAD", "SKU-001", StockMovement.Direction.IN, 0, "WH-A");
        } catch (IllegalArgumentException expected) {
            rejected = true;
        }
        System.out.println("T03 zero quantity: expected rejection; observed " + (rejected ? "rejected" : "accepted")
                + "; " + (rejected ? "PASS" : "FAIL"));
        if (rejected) passed++;

        if (passed != 3) throw new AssertionError("Validation failed: " + passed + "/3");
        System.out.println("Validation result: " + passed + "/3 passed");
    }
}
