//package arrays;                  

public class BinarySearch {
    public static int binarySearch(int[] number, int key) {
        int start = 0;
        int end = number.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (number[mid] == key) {
                return mid; // Target found
            } else if (number[mid] < key) {
                start = mid + 1; // Search in the right half
            } else {
                end = mid - 1; // Search in the left half
            }
        }

        return -1; // Target not found
    }
    public static void main(String[] args) {
        int[] number = {2, 4, 6, 8, 10, 12, 14};
        int key = 10;

        int result = binarySearch(number, key);
        // if (result != -1) {
        //     System.out.println("Element found at index: " + result);
        // } else {
        //     System.out.println("Element not found in the array.");
        // }
        System.out.println(result);
    }
}
