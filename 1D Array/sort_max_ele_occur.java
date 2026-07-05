import java.util.*;

class Test {

    public static void sorting_arr() {
        int arr[] = {5, 8, 6, 12, 9, 6, 8, 5, 5 , 13};
        int i, j, temp;
        int maxCount = 0;
        int maxElement = arr[0];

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

        for(i = 0; i < arr.length; i++)
        {
            int count = 0;

            
            for(j = 0; j < arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                }
            }

            
            if(count > maxCount)
            {
                maxCount = count;
                maxElement = arr[i];
            }
        }

        System.out.println("Element with maximum occurrence = " + maxElement);
        System.out.println("It occurs " + maxCount + " times");
    }


    public static void main(String arg[]) {
        sorting_arr();
    }
}
