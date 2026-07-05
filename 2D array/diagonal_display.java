import java.util.Scanner;

class Diagonal
{
    int a[][];
    int r, c;

    Diagonal(int r, int c)
    {
        this.r = r;
        this.c = c;
        a = new int[r][c];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }
    }

    void displayDiagonal()
    {
        System.out.println("\nDiagonal Elements:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                if (i == j)
                    System.out.print(a[i][j] + "\t");
                else
                    System.out.print("\t"); 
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

        Diagonal obj = new Diagonal(r, c);
        obj.displayDiagonal();

        sc.close();
    }
}

/*

o/p-

C:\Users\hp\Desktop\java dsa\2D array>java Test
Enter rows and columns:
3
2
Enter elements of matrix:
1
2
3
4
5
6

Diagonal Elements:
1
        4

*/