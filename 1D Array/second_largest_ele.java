import java.util.*;

class Test
{
    static void largest_and_second_largest(int arr[])
    {
        int index;
        int big = Integer.MIN_VALUE;
        int sbig = Integer.MIN_VALUE;

        for(index = 0; index < arr.length; index++)
        {
            if(arr[index] > big)
            {
                sbig = big;
                big = arr[index];
            }
            else if(arr[index] > sbig && arr[index] != big)
            {
                sbig = arr[index];
            }
        }

        System.out.println("Largest element = " + big);
        System.out.println("Second largest element = " + sbig);
    }

    static void input(int arr[])
    {
        int index;
        Scanner sc = new Scanner(System.in);

        for(index = 0; index < arr.length; index++)
        {
            arr[index] = sc.nextInt();
        }
    }

    public static void main(String arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int size = sc.nextInt();

        if(size < 2)
        {
            System.out.println("Array must have at least two elements");
            return;
        }

        int arr[] = new int[size];

        System.out.println("Enter " + size + " elements:");
        input(arr);

        largest_and_second_largest(arr);
    }
}
