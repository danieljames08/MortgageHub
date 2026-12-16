import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ===== 1. CREATE a generic class: T is a placeholder type =====
class Box<T> {
    private final T value;
    Box(T value) { this.value = value; }          // INPUT: a value of type T
    T get() { return value; }                     // OUTPUT: the same type T
}

// ===== 2. CREATE a generic class with two type parameters =====
class Store<ID, T> {
    private final Map<ID, T> items = new HashMap<>();

    void save(ID id, T item) { items.put(id, item); }  // INPUT: an ID and an item
    T findById(ID id) { return items.get(id); }         // OUTPUT: the item, or null
    List<T> findAll() { return new ArrayList<>(items.values()); }
    int count() { return items.size(); }
}

class Lead {
    final String name;
    Lead(String name) { this.name = name; }
    public String toString() { return "Lead " + name; }
}

public class GenericsDemo {
    // ===== 3. CREATE a generic method: <T> before the return type =====
    static <T> T firstOrNull(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }

    // ===== 4. CALL everything =====
    public static void main(String[] args) {
        Box<String> nameBox = new Box<>("Anita");       // T becomes String
        Box<Long> amountBox = new Box<>(2_500_000L);    // T becomes Long
        Box<int> b = new Box<>(5);              //unexpected type. wont work for primitives. only wrapper classes, objects.
        String name = nameBox.get();                    // no cast needed
        long amount = amountBox.get();
        System.out.println(name + " " + amount);

        Store<String, Lead> leads = new Store<>();      // ID = String, T = Lead
        leads.save("L1", new Lead("Anita"));
        leads.save("L2", new Lead("Ravi"));
        // leads.save("L3", 4_000_000L); // incompatible types error long cannot be converted to load
        System.out.println(leads.findById("L2"));
        System.out.println(leads.count());

        Store<Integer, Long> loans = new Store<>();     // same class, different types
        loans.save(101, 4_000_000L);
        System.out.println(loans.findById(101));

        Store<String, Long> testing = new Store<>();
        testing.save("L3", 7_000_000L);
        System.out.println(testing.findById("L3"));


        System.out.println(firstOrNull(List.of("x", "y")));  // T = String
        System.out.println(firstOrNull(List.of(10, 20)));    // T = Integer
    }
}