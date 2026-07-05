import java.util.*;

class Test
{
    static void alternate_merge(int arr1[], int size1, int arr2[], int size2, int arr3[])
    {
        int i, j, temp, index = 0;

        
        for(i = 0; i < size1 - 1; i++)
        {
            for(j = i + 1; j < size1; j++)
            {
                if(arr1[i] > arr1[j])
                {
                    temp = arr1[i];
                    arr1[i] = arr1[j];
                    arr1[j] = temp;
                }
            }
        }

        System.out.println("Sorted array1:");
        for(i = 0; i < size1; i++)
        {
            System.out.print(arr1[i] + " ");
        }

        System.out.println();

        
        for(i = 0; i < size2 - 1; i++)
        {
            for(j = i + 1; j < size2; j++)
            {
                if(arr2[i] > arr2[j])
                {
                    temp = arr2[i];
                    arr2[i] = arr2[j];
                    arr2[j] = temp;
                }
            }
        }

        System.out.println("Sorted array2:");
        for(i = 0; i < size2; i++)
        {
            System.out.print(arr2[i] + " ");
        }

        System.out.println();

        
        int p = 0, q = 0;

        while(p < size1 && q < size2)
        {
            if(arr1[p] < arr2[q])
            {
                arr3[index++] = arr1[p++];
            }
            else
            {
                arr3[index++] = arr2[q++];
            }
        }

        while(p < size1)
        {
            arr3[index++] = arr1[p++];
        }

        while(q < size2)
        {
            arr3[index++] = arr2[q++];
        }

        System.out.println("Sorted merged array:");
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

        alternate_merge(arr1, size1, arr2, size2, arr3);
    }
}
