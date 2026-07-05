import java.util.*;

class Test
{
    static void intersection(int arr1[], int size1, int arr2[], int size2, int arr3[])
    {
        int i, j, index = 0;

        for(i = 0; i < size1; i++)
        {
            for(j = 0; j < size2; j++) # similar to deletion inside one arr , but i and j point to sizes of array1 and array2
            {
                if(arr1[i] == arr2[j])
                {
                    arr3[index] = arr1[i];
                    index++;
                    break;
                }
            }
        }

        System.out.println("Same elements in arrays are:");
        for(i = 0; i < index; i++)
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

        intersection(arr1, size1, arr2, size2, arr3);
    }
}
