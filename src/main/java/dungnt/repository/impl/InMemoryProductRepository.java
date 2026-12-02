package dungnt.repository.impl;

import dungnt.entity.Product;
import dungnt.repository.Repository;

import java.util.*;

public class InMemoryProductRepository implements Repository<Product, Integer> {
    private final Map<Integer, Product> storage = new LinkedHashMap<>();

    @Override
    public Product save(Product entity) {
        if (entity == null || entity.getID() == null) {
            throw new IllegalArgumentException("Product hoặc ID không hợp lệ");
        }
        storage.put(entity.getID(), entity);
        return entity;
    }

    @Override
    public Optional<Product> findById(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean delete(Integer id) {
        if (id == null) {
            return false;
        }
        return storage.remove(id) != null;
    }
}
