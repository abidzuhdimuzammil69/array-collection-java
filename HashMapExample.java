import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    private HashMap<Integer, String> studentMap;

    public HashMapExample() {
        studentMap = new HashMap<>();
        studentMap.put(101, "Andi");
        studentMap.put(102, "Budi");
        studentMap.put(103, "Cici");
    }

    public void showHashMap() {
        System.out.println("=== Data HashMap ===");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Nama: " + entry.getValue());
        }
    }
}
