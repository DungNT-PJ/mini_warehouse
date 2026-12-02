package dungnt.repository;

import dungnt.entity.Product;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    public T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean delete(ID id);
}
