import java.util.*;

class Test {

    public static void sorting_arr() {
        int arr[] = {5, 5, 6, 72, 72, 12, 10};
        int i, j, temp;

        // sorting
        for (i = 0; i < arr.length - 1; i++) {
            for (j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        
        for (i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[0]) {
                System.out.println("2nd Smallest element = " + arr[i]);
                break;
            }
        }

        
        for (i = arr.length - 2; i >= 0; i--) {
            if (arr[i] != arr[arr.length - 1]) {
                System.out.println("2nd Largest element = " + arr[i]);
                break;
            }
        }
    }

    public static void main(String arg[]) {
        sorting_arr();
    }
}
