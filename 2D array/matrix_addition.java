import java.util.*;

class MatrixAddition
{
    int a[][];
    int b[][];
    int sum[][];
    int r, c;
    Scanner sc;

    
    MatrixAddition(int rows, int cols)
    {
        sc = new Scanner(System.in);
        r = rows;
        c = cols;

        a = new int[r][c];
        b = new int[r][c];
        sum = new int[r][c];

        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                b[i][j] = sc.nextInt();
            }
        }
    }

    
    void add()
    {
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
    }

    
    void display()
    {
        System.out.println("Resultant Matrix after Addition:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                System.out.print(sum[i][j] + "\t");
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

        System.out.println("Enter number of rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        
        MatrixAddition obj = new MatrixAddition(r, c);

        
        obj.add();

        
        obj.display();

        sc.close();
    }
}


/* 

o/p-

C:\Users\hp\Desktop\java dsa\2D array>java Test
Enter number of rows and columns:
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
Resultant Matrix after Addition:
6       8
10      12 

*/