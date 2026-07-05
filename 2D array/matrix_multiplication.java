import java.util.*;

class MatrixMultiplication
{
    int a[][];
    int b[][];
    int mul[][];
    int r1, c1, r2, c2;
    Scanner sc;

    
    MatrixMultiplication(int rows1, int cols1, int rows2, int cols2)
    {
        sc = new Scanner(System.in);

        r1 = rows1;
        c1 = cols1;
        r2 = rows2;
        c2 = cols2;

        a = new int[r1][c1];
        b = new int[r2][c2];
        mul = new int[r1][c2];

        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r1; i++)
        {
            for (int j = 0; j < c1; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r2; i++)
        {
            for (int j = 0; j < c2; j++)
            {
                b[i][j] = sc.nextInt();
            }
        }
    }

    
    void multiply()
    {
        for (int i = 0; i < r1; i++)
        {
            for (int j = 0; j < c2; j++)
            {
                mul[i][j] = 0;
                for (int k = 0; k < c1; k++)
                {
                    mul[i][j] = mul[i][j] + a[i][k] * b[k][j];
                }
            }
        }
    }

    
    void display()
    {
        System.out.println("Resultant Matrix after Multiplication:");
        for (int i = 0; i < r1; i++)
        {
            for (int j = 0; j < c2; j++)
            {
                System.out.print(mul[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

class Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns of first matrix:");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        System.out.println("Enter rows and columns of second matrix:");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        
        if (c1 != r2)
        {
            System.out.println("Matrix multiplication not possible");
        }
        else
        {
            MatrixMultiplication obj =
                new MatrixMultiplication(r1, c1, r2, c2);

            obj.multiply();
            obj.display();
        }

        sc.close();
    }
}

/* 

o/p-

C:\Users\hp\Desktop\java dsa\2D array>java Test
Enter rows and columns of first matrix:
2
2
Enter rows and columns of second matrix:
2
2
Enter elements of first matrix:
1
2
3
4
Enter elements of second matrix:
5
6
7
8
Resultant Matrix after Multiplication:
19      22
43      50

*/