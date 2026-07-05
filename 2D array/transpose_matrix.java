import java.util.*;

class Matrix_Transpose
{
    int a[][];
    int t[][];
    int r, c;

    Matrix_Transpose(int rows, int cols)
    {
        r = rows;
        c = cols;

        a = new int[r][c];
        t = new int[c][r];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements of matrix A:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }
    }

    void transpose()
    {
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                t[j][i] = a[i][j];
            }
        }
    }

    void displayA()
    {
        System.out.println("\nOriginal Matrix A:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }

    void displayT()
    {
        System.out.println("\nTranspose Matrix T:");
        for (int i = 0; i < c; i++)
        {
            for (int j = 0; j < r; j++)
            {
                System.out.print(t[i][j] + "\t");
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

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        Matrix_Transpose obj = new Matrix_Transpose(r, c);

        obj.displayA();
        obj.transpose();
        obj.displayT();

        sc.close();
    }
}

/*

o/p-

C:\Users\hp\Desktop\java dsa\2D array>java Test
Enter rows and columns:
3
2
Enter elements of matrix A:
1
2
3
4
5
6

Original Matrix A:
1       2
3       4
5       6

Transpose Matrix T:
1       3       5
2       4       6

*/