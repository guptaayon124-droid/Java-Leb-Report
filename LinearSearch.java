public class LinearSearch {

    public static void main(String[] args) {

        int[] arr = {25, 10, 45, 5, 30};

        int search = 45;
        int location = -1;

        int max = arr[0];
        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == search) {
                location = i;
            }

            if (arr[i] > max) {
                max = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        if (location != -1) {
            System.out.println(
                "Item found at position " + (location + 1));
        } else {
            System.out.println("Item not found");
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
}