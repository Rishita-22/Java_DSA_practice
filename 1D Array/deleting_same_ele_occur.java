import java.util.*;

class Test
{
    static void delete_all(int arr[], int size, int element)
    {
        int index, k;
        boolean found = false;

        for(index = 0; index < size; index++)
        {
            if(arr[index] == element)
            {
                found = true;

                
                for(k = index; k < size - 1; k++)
                {
                    arr[k] = arr[k + 1];
                }

                size--;     
                index--;    
            }
        }

        if(!found)
        {
            System.out.println("Element not found");
            return;
        }

        System.out.println("Array after deleting element:");
        for(index = 0; index < size; index++)
        {
            System.out.print(arr[index] + " ");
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

        System.out.println("Enter " + size + " elements:");
        input(arr);

        System.out.println("Enter element to delete:");
        int element = sc.nextInt();

        delete_all(arr, size, element);
    }
}
