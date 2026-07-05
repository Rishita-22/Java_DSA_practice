import java.util.*;

import java.util.*;

class Test {

    public static void sorting_arr() {
        int arr[] = {5, 8, 6, 12, 9, 6, 8,5,5};
        int i, j, temp;
        int count=1;

        for (i = 0; i < arr.length - 1; i++) {
            for (j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("Sorted array:");
        for (i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for (i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i+1]) {
                count++;
            }
            else {
                 System.out.println("Element " + arr[i] + " occurs " + count + " times");
                 count = 1;
            }
            
        }
    }



    // static void input(int arr[])
    // {
    //     int index;
    //     Scanner sc = new Scanner(System.in);

    //     for(index = 0; index < arr.length; index++)
    //     {
    //         arr[index] = sc.nextInt();
    //     }
    // }

    public static void main(String arg[])
    {
        Scanner sc = new Scanner(System.in);

        // System.out.println("enter array size ");
        // int size = sc.nextInt();

        // int arr[] = new int[size];

        // System.out.println("enter " + size + " elements");
        // input(arr);

        sorting_arr();
    }
}