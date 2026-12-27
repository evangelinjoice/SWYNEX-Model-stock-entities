package com.swynex.warehouse;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static List<StockMovement> readCsv(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<StockMovement> result = new ArrayList<>();
        if (lines.isEmpty()) return result;
        String[] header = lines.get(0).split(",", -1);
        List<String> required = List.of("movement_id", "sku", "direction", "quantity", "warehouse");
        if (!Arrays.asList(header).equals(required))
            throw new IllegalArgumentException("CSV header must be: " + String.join(",", required));
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).isBlank()) continue;
            String[] c = lines.get(i).split(",", -1);
            if (c.length != 5) throw new IllegalArgumentException("row " + (i + 1) + ": expected 5 fields");
            StockMovement.Direction direction;
            try {
                direction = switch (c[2].trim().toLowerCase(Locale.ROOT)) {
                    case "in" -> StockMovement.Direction.IN;
                    case "out" -> StockMovement.Direction.OUT;
                    default -> throw new IllegalArgumentException("direction must be in or out");
                };
                result.add(new StockMovement(c[0].trim(), c[1].trim(), direction,
                        Integer.parseInt(c[3].trim()), c[4].trim()));
            } catch (RuntimeException ex) {
                throw new IllegalArgumentException("row " + (i + 1) + ": " + ex.getMessage(), ex);
            }
        }
        Set<String> ids = new HashSet<>();
        for (StockMovement m : result)
            if (!ids.add(m.getMovementId())) throw new IllegalArgumentException("duplicate movement_id: " + m.getMovementId());
        return result;
    }

    public static void writeSummary(List<StockMovement> movements, Path output) throws IOException {
        Map<String, Integer> balances = new TreeMap<>();
        for (StockMovement m : movements) {
            String key = m.getSku() + "," + m.getWarehouse();
            int delta = m.getDirection() == StockMovement.Direction.IN ? m.getQuantity() : -m.getQuantity();
            balances.merge(key, delta, Integer::sum);
        }
        try (BufferedWriter w = Files.newBufferedWriter(output)) {
            w.write("sku,warehouse,net_quantity_from_movements\n");
            for (var e : balances.entrySet()) {
                String[] key = e.getKey().split(",", 2);
                w.write(key[0] + "," + key[1] + "," + e.getValue() + "\n");
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Path input = args.length > 0 ? Path.of(args[0]) : Path.of("data/practice-data.csv");
        Path output = args.length > 1 ? Path.of(args[1]) : Path.of("output/stock-summary.csv");
        List<StockMovement> movements = readCsv(input);
        Files.createDirectories(output.toAbsolutePath().getParent());
        writeSummary(movements, output);
        System.out.println("Processed movements: " + movements.size());
        System.out.println("Stock summary written to: " + output);
    }
}
