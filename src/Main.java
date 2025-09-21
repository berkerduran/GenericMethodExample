//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println(); // satır sonu
    }
    public static void main(String[] args) {


            Integer[] intArray = {1, 2, 3, 4, 5};
            String[] strArray = {"Java", "Generics", "Ödev"};
            Double[] doubleArray = {1.1, 2.2, 3.3};

            // Kullanım
            printArray(intArray);
            printArray(strArray);
            printArray(doubleArray);
        }
}

