import java.util.List;

public interface Repository<T, ID> {
    T save(ID id, T item);
    T findById(ID id);          // return null if missing
    List<T> findAll();
    int count();
    default boolean existsById(ID id) { return findById(id) != null; }
}