import java.util.*;

class Test
{
    static void delete_index(int arr[], int size, int pos)
    {
        int index;

        
        for(index = pos; index < size - 1; index++)
        {
            arr[index] = arr[index + 1];
        }

        System.out.println("Array after deleting index:");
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

        System.out.println("Enter index to delete:");
        int pos = sc.nextInt();

        if(pos < 0 || pos >= size)
        {
            System.out.println("Invalid index");
            return;
        }

        delete_index(arr, size, pos);
    }
}
