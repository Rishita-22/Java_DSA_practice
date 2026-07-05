import java.util.*;

class Test
{
    static void alternate_merge(int arr1[], int size1, int arr2[], int size2, int arr3[])
    {
        int i = 0, j = 0, k = 0;

        while(i < size1 && j < size2)
        {
            arr3[k] = arr1[i];
            k++;
            i++;

            arr3[k] = arr2[j];
            k++;
            j++;
        }

        while(i < size1)
        {
            arr3[k++] = arr1[i++];
        }

        while(j < size2)
        {
            arr3[k++] = arr2[j++];
        }

        System.out.println("Alternate merged array:");
        for(int index = 0; index < size1 + size2; index++)
        {
            System.out.print(arr3[index] + " ");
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

        alternate_merge(arr1, size1, arr2, size2, arr3);
    }
}
