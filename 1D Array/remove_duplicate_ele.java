import java.util.*;

class Test
{
    static void remove_duplicates(int arr[], int size)
    {
        int i, j, k;

        for(i = 0; i < size; i++)
        {
            for(j = i + 1; j < size; j++)
            {
                if(arr[i] == arr[j])
                {
                    
                    for(k = j; k < size - 1; k++)
                    {
                        arr[k] = arr[k + 1];
                    }

                    size--;   
                    j--;      
                }
            }
        }

        System.out.println("Array after removing duplicates:");
        for(i = 0; i < size; i++)
        {
            System.out.print(arr[i] + " ");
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

        remove_duplicates(arr, size);
    }
}
