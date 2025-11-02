package repository;

import java.util.List;

public interface CrudRepository<T, ID> {
    boolean save(T t);
    boolean update(T t);
    boolean delete(ID id);
    T searchBy(ID id);
    List<T> getAll();

}
