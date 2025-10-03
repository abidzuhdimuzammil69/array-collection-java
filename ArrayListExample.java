import java.util.ArrayList;

public class ArrayListExample {
    private ArrayList<String> names;

    public ArrayListExample() {
        names = new ArrayList<>();
        names.add("Andi");
        names.add("Budi");
        names.add("Cici");
    }

    public void showArrayList() {
        System.out.println("=== Data ArrayList ===");
        for (String name : names) {
            System.out.println("Nama: " + name);
        }
    }
}
