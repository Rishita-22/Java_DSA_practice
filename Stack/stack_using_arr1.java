import java.util.Scanner;

class My_Stack
{
    int max_size; // final int max;
    int stack[];
    int top;

    My_Stack(int max_size)
    {
        this.max_size = max_size;
        stack = new int[max_size];
        top = -1;
    }

    void push(int ele)
    {
        if (top == max_size - 1)
        {
            System.out.println("Stack Overflow");
            return;
        }

        top++;
        stack[top] = ele;
        System.out.println(ele + " data inserted");
    }

    void pop()
    {
        if (top == -1)
        {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println("Deleted element = " + stack[top]);
        // arr[top]=0;
        top--;
    }

    void peek()
    {
        if (top == -1)
        {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println("Top element = " + stack[top]);
    }

    void display()
    {
        if (top == -1)
        {
            System.out.println("Stack is empty");
            return;
        }
        // int i = top;
        System.out.println("Stack elements are:");
        for (int i = top; i >= 0; i--)  //while(i>=0){ system.out.println (arr[i]) , i--};
        {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        My_Stack s = new My_Stack(size);

        while (true)
        {
            System.out.println("\n1.Push");
            System.out.println("2.Pop");
            System.out.println("3.Peek");
            System.out.println("4.Display");
            System.out.println("5.Exit");

            int ch = sc.nextInt();  //use switch case

            if (ch == 1)
            {
                System.out.print("Enter element to push: ");
                s.push(sc.nextInt());
            }

            if (ch == 2)
                s.pop();

            if (ch == 3)
                s.peek();

            if (ch == 4)
                s.display();

            if (ch == 5)
                System.exit(0);

            if (ch < 1 || ch > 5)
                System.out.println("Invalid choice");
        }
    }
}
