package Twodarr;

public class createArr {
    public static void main(String[] args) {
        int[][] arr = new int[3][4]; // 3 rows and 4 columns

        // Initialize the array with values
        int value = 1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = value++;
            }
        }

        // Print the array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    } 
}
