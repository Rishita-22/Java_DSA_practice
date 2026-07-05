import java.util.*;

class Test
{
    static void largest_ele(int arr[])
    {
        int index;
        int big=arr[0];
        for(index=1;index<arr.length;index++)
	   {
               if(big<arr[index])
               {
                 big=arr[index];
               } 
	   }
	   System.out.println("largest element="+big);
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

        System.out.println("enter array size ");
        int size = sc.nextInt();

        int arr[] = new int[size];

        System.out.println("enter " + size + " elements");
        input(arr);

        largest_ele(arr);
    }
}