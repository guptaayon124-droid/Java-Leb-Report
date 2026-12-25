public class BinarySearch {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        int search = 50;

        int low = 0;
        int high = arr.length - 1;

        int location = -1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] == search) {
                location = mid;
                break;
            }

            else if (search < arr[mid]) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        if (location != -1) {
            System.out.println(
                "Item found at position " + (location + 1));
        } else {
            System.out.println("Item not found");
        }
    }
}