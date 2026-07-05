import java.util.*;

class Test
{
    static void merge(int arr1[], int size1, int arr2[], int size2, int arr3[])
    {
        int i, index = 0;

       
        for(i = 0; i < size1; i++)
        {
            arr3[index] = arr1[i];
            index++;
        }

        
        for(i = 0; i < size2; i++)
        {
            arr3[index] = arr2[i];
            index++;
        }

        System.out.println("Merged array:");
        for(i = 0; i < size1 + size2; i++)
        {
            System.out.print(arr3[i] + " ");
        }
    }

    static void input(int arr[])
    {
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
    }

    public static void main(String arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array1:");
        int size1 = sc.nextInt();
        int arr1[] = new int[size1];

        System.out.println("Enter elements of array1:");
        input(arr1);

        System.out.println("Enter size of array2:");
        int size2 = sc.nextInt();
        int arr2[] = new int[size2];

        System.out.println("Enter elements of array2:");
        input(arr2);

        int arr3[] = new int[size1 + size2];

        merge(arr1, size1, arr2, size2, arr3);
    }
}
