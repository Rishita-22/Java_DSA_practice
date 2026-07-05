import java.util.Scanner;

class MatrixTransposeSame
{
    int a[][];
    int n;

    
    MatrixTransposeSame(int n)
    {
        this.n = n;
        a = new int[n][n];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }
    }

    
    void display()
    {
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }

    
    void transposeSame()
    {
        int temp;
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (i < j)   
                {
                    temp = a[i][j];
                    a[i][j] = a[j][i];
                    a[j][i] = temp;
                }
            }
        }
    }
}

class Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter order of square matrix:");
        int n = sc.nextInt();

        MatrixTransposeSame obj = new MatrixTransposeSame(n);

        System.out.println("\nOriginal Matrix:");
        obj.display();

        obj.transposeSame();

        System.out.println("\nTranspose Matrix (Same Matrix):");
        obj.display();

        sc.close();
    }
}

/*

o/p-

C:\Users\hp\Desktop\java dsa\2D array>java Test
Enter order of square matrix:
2
Enter elements of matrix:
1
2
3
4

Original Matrix:
1       2
3       4

Transpose Matrix (Same Matrix):
1       3
2       4

*/
