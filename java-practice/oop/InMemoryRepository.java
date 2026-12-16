import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;


public class InMemoryRepository<T,ID> implements Repository<T,ID>{
    private final Map<ID, T> store = new HashMap<>();

    @Override
    public List<T> findAll(){
        return new ArrayList<>(store.values());
    }

    @Override
    public T save(ID id, T item){
        store.put(id, item);
        return item;
    }

    @Override
    public T findById(ID id){
        return store.get(id);
    }

    @Override
    public int count(){
        return store.size();
    }

}   