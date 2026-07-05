import java.util.*;

class Test
{
    static void even_odd(int arr[])
    {
        int i, even_index = 0, odd_index = 0;

        int arr_even[] = new int[arr.length];
        int arr_odd[] = new int[arr.length];

        for(i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                arr_even[even_index] = arr[i];
                even_index++;
            }
            else
            {
                arr_odd[odd_index] = arr[i];
                odd_index++;
            }
        }

        System.out.println("Even elements:");
        for(i = 0; i < even_index; i++)
        {
            System.out.print(arr_even[i] + " ");
        }

        System.out.println();

        System.out.println("Odd elements:");
        for(i = 0; i < odd_index; i++)
        {
            System.out.print(arr_odd[i] + " ");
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

        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter elements:");
        input(arr);

        even_odd(arr);
    }
}
