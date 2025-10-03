public class ArrayExample {
    private String[] fruits;

    public ArrayExample() {
        fruits = new String[3];
        fruits[0] = "Apel";
        fruits[1] = "Jeruk";
        fruits[2] = "Mangga";
    }

    public void showArray() {
        System.out.println("=== Data Array ===");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("Buah ke-" + (i + 1) + ": " + fruits[i]);
        }
    }
}
