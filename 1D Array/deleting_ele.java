import java.util.*;

class Test
{
    static void delete_element(int arr[], int size, int element)
    {
        int index, pos = -1;

        for(index = 0; index < size; index++)
        {
            if(arr[index] == element)
            {
                pos = index;
                break;
            }
        }

        if(pos == -1)
        {
            System.out.println("Element not found");
            return;
        }

        for(index = pos; index < size - 1; index++)
        {
            arr[index] = arr[index + 1];
        }

        System.out.println("Array after deleting element:");
        for(index = 0; index < size - 1; index++)
        {
            System.out.print(arr[index] + " ");
        }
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

        int arr[] = new int[size];

        System.out.println("Enter " + size + " elements:");
        input(arr);

        System.out.println("Enter element to delete:");
        int element = sc.nextInt();

        delete_element(arr, size, element);
    }
}
