import java.util.Scanner;

class MatrixRowSum
{
    int a[][];
    int b[][];
    int r, c;

    MatrixRowSum(int r, int c)
    {
        this.r = r;
        this.c = c;

        a = new int[r][c];
        b = new int[r + 1][c];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
                b[i][j] = a[i][j];   
            }
        }
    }

    void addSumRow()
    {
        for (int j = 0; j < c; j++)
        {
            int sum = 0;
            for (int i = 0; i < r; i++)
            {
                sum += a[i][j];
            }
            b[r][j] = sum; // last row
        }
    }

    void display()
    {
        System.out.println("\nMatrix with Sum Row:");
        for (int i = 0; i <= r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                System.out.print(b[i][j] + "\t");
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

        MatrixRowSum obj = new MatrixRowSum(r, c);
        obj.addSumRow();
        obj.display();
    }
}
