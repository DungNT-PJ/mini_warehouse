package dungnt.repository.impl;

import dungnt.entity.Product;
import dungnt.repository.Repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.*;

public class CsvProductRepository implements Repository<Product, Integer> {
    private static final String HEADER = "id,name,unitPrice";
    private final Path csvPath;

    public CsvProductRepository(Path csvPath) {
        if (csvPath == null) {
            throw new IllegalArgumentException("csvPath không được null");
        }
        this.csvPath = csvPath;
        initFileIfNeeded();
    }

    private void initFileIfNeeded() {
        try {
            Path parent = csvPath.getParent();
            if (parent != null && !Files.exists(parent)) {
                Files.createDirectories(parent);
            }
            if (!Files.exists(csvPath)) {
                try (BufferedWriter writer = Files.newBufferedWriter(csvPath, StandardCharsets.UTF_8)) {
                    writer.write(HEADER);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Không thể khởi tạo file CSV: " + csvPath, e);
        }
    }
    private List<String> splitCsvLine(String line){
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '\"') {
                    current.append('\"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        result.add(current.toString());
        return result;
    }

    private Product parseLine(String line){
        List<String> cols = splitCsvLine(line);
        if (cols.size() < 3) {
            throw new IllegalArgumentException("Dòng CSV không đủ cột: " + line);
        }
        Integer id = Integer.parseInt(cols.get(0).trim());
        String name = cols.get(1).trim();
        BigDecimal unitPrice = new BigDecimal(cols.get(2).trim());
        return new Product(id, name, unitPrice);
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        boolean mustQuote = value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r");
        String escaped = value.replace("\"", "\"\"");
        return mustQuote ? "\"" + escaped + "\"" : escaped;
    }

    private String formatLine(Product product) {
        return String.join(",",
                escapeCsv(product.getId().toString()),
                escapeCsv(product.getName()),
                escapeCsv(product.getSalePrice() != null ? product.getSalePrice().toPlainString() : "0")
        );
    }

    private Map<Integer, Product> loadAllAsMap() {
        Map<Integer, Product> map = new LinkedHashMap<>();
        if (!Files.exists(csvPath)) {
            return map;
        }
        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line;
            boolean isFirstLine = true;
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    if (line.trim().equalsIgnoreCase(HEADER)) {
                        continue;
                    }
                }
                if (line.isBlank()) {
                    continue;
                }
                Product product = parseLine(line);
                map.put(product.getId(), product);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Lỗi khi đọc file CSV: " + csvPath, e);
        }
        return map;
    }

    private void writeAllFromMap(Map<Integer, Product> map) {
        initFileIfNeeded();
        Path tempFile = csvPath.resolveSibling(csvPath.getFileName().toString() + ".tmp");

        try {
            try (BufferedWriter writer = Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8)) {
                writer.write(HEADER);
                writer.newLine();
                for (Product product : map.values()) {
                    writer.write(formatLine(product));
                    writer.newLine();
                }
            }
            Files.move(tempFile, csvPath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            try {
                Files.deleteIfExists(tempFile);
            } catch (IOException ignored) {
            }
            throw new UncheckedIOException("Lỗi khi ghi file CSV: " + csvPath, e);
        }
    }

    @Override
    public Product save(Product entity) {
        if (entity == null || entity.getId() == null || entity.getId().toString().isBlank()) {
            throw new IllegalArgumentException("Product hoặc ID không hợp lệ");
        }
        Map<Integer, Product> map = loadAllAsMap();
        map.put(entity.getId(), entity);
        writeAllFromMap(map);
        return entity;
    }

    @Override
    public Optional<Product> findById(Integer id) {
        if (id == null || id.toString().isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(loadAllAsMap().get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(loadAllAsMap().values());
    }

    @Override
    public boolean delete(Integer id) {
        if (id == null || id.toString().isBlank()) {
            return false;
        }
        Map<Integer, Product> map = loadAllAsMap();
        Product removed = map.remove(id);
        if (removed == null) {
            return false;
        }
        writeAllFromMap(map);
        return true;
    }


}
