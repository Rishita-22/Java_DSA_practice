import java.util.*;

class Test {

    public static void sorting_arr() {
        int arr[] = {5, 8, 6, 12, 9, 6, 8, 5, 5 , 13};
        int i, j, temp;
        int count = 1;

        // Sorting
        for (i = 0; i < arr.length - 1; i++) {
            for (j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        // Print sorted array
        System.out.println("Sorted array:");
        for (i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Count occurrences
        for (i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                count++;
            } else {
                System.out.println("Element " + arr[i] + " occurs " + count + " times");
                count = 1;
            }
        }

        // Print last element count
        System.out.println("Element " + arr[i] + " occurs " + count + " times");
    }

    public static void main(String arg[]) {
        sorting_arr();
    }
}
