import java.util.*;

class Test
{
    static void union(int arr1[], int size1, int arr2[], int size2, int arr3[])
    {
        int i, j, index = 0;
        boolean found;

        for(i = 0; i < size1; i++)
            arr3[index++] = arr1[i];

        for(i = 0; i < size2; i++)
        {
            found = false;
            for(j = 0; j < index; j++)
            {
                if(arr2[i] == arr3[j])
                {
                    found = true;
                    break;
                }
            }
            if(!found)
                arr3[index++] = arr2[i];
        }

        System.out.println("Union:");
        for(i = 0; i < index; i++)
            System.out.print(arr3[i] + " ");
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

        union(arr1, size1, arr2, size2, arr3);
    }
}

/* o/p - 

C:\Users\hp\Desktop\java dsa\1D Array>java Test
Enter size of array1:
4
Enter elements of array1:
1
2
3
4
Enter size of array2:
2
Enter elements of array2:
5
6
Union:
1 2 3 4 5 6

*/
