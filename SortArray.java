import java.util.Scanner;

public class SortArray {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        // Input Array Size
        System.out.print("Enter the Number of Elements in the Array : ");
        int n = Scanner.nextInt();
        int[] array = new int[n];

        // Input Array Elements
        System.out.println("Enter the Elements of the Array:");
        for (int i = 0; i < n; i++) {
            array[i] = Scanner.nextInt();
        }

        // Sorting the array in ascending order using bubble sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap array[j] and array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        // Display Sorted Array
        System.out.println("Sorted array in ascending order:");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        Scanner.close();
    }
}