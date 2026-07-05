import java.util.*;

class Test
{
    static void unique_difference(int arr1[], int size1, int arr2[], int size2)
{
    int i, j;
    boolean found;

    System.out.println("Unique Difference:");

    // A - B
    for(i = 0; i < size1; i++)
    {
        found = false;
        for(j = 0; j < size2; j++)
        {
            if(arr1[i] == arr2[j])
            {
                found = true;
                break;
            }
        }
        if(!found)
            System.out.print(arr1[i] + " ");
    }

    // B - A
    for(i = 0; i < size2; i++)
    {
        found = false;
        for(j = 0; j < size1; j++)
        {
            if(arr2[i] == arr1[j])
            {
                found = true;
                break;
            }
        }
        if(!found)
            System.out.print(arr2[i] + " ");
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

        unique_difference(arr1, size1, arr2, size2);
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
3
Enter elements of array2:
3
4
6
Unique Difference:
1 2 6

*/