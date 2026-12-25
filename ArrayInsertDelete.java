import java.util.Arrays;

public class ArrayInsertDelete {
    public static void main(String[] args) {

        int[] arr = new int[10];

        int[] data = {10, 20, 30, 40, 50};
        int n = 5;

        for (int i = 0; i < n; i++) {
            arr[i] = data[i];
        }

        // Insertion
        int position = 2;
        int value = 25;

        for (int i = n; i > position; i--) {
            arr[i] = arr[i - 1];
        }

        arr[position] = value;
        n++;

        System.out.println("After Insertion:");
        System.out.println(Arrays.toString(
            Arrays.copyOf(arr, n)));

        // Deletion
        int deletePosition = 3;

        for (int i = deletePosition; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        n--;

        System.out.println("After Deletion:");
        System.out.println(Arrays.toString(
            Arrays.copyOf(arr, n)));
    }
}