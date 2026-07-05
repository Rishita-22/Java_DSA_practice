import java.util.*;

class Test
{
    public static void main(String arg[])
    {
        int arr[] = {5, 8, 6, 12, 9, 6, 8};

        int i, j;
        int maxCount = 0;
        int maxElement = arr[0];

       
        for(i = 0; i < arr.length; i++)
        {
            int count = 0;

            
            for(j = 0; j < arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                }
            }

            
            if(count > maxCount)
            {
                maxCount = count;
                maxElement = arr[i];
            }
        }

        System.out.println("Element with maximum occurrence = " + maxElement);
        System.out.println("It occurs " + maxCount + " times");
    }
}
