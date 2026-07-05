import java.util.Scanner;

class C_Queue
{
    int max_size;
    int queue[];
    int front, rear;

    C_Queue(int max_size)
    {
        this.max_size = max_size;
        queue = new int[max_size];
        front = -1;
        rear = -1;
    }

    void enqueue(int ele)
    {
        if ((front == 0 && rear == max_size - 1) || (rear + 1 == front))
        {
            System.out.println("Queue Overflow");
            return;
        }

        if (front == -1)
        {
            front = 0;
            rear = 0;
        }
        else if (rear == max_size - 1)
        {
            rear = 0;
        }
        else
        {
            rear++;
        }

        queue[rear] = ele;
        System.out.println(ele + " data inserted");

       
    }

    void dequeue()
    {
        if (front == -1)
        {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println("Deleted element = " + queue[front]);

        if (front == rear)
        {
            front = -1;
            rear = -1;
            return;
        }

        if (front == max_size - 1)
            front = 0;
        else
            front++;
    }

    void peek()
    {
        if (front == -1)
        {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Front element = " + queue[front]);
    }

    void display()
    {
        if (front == -1)
        {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Queue elements are:");

        if (front <= rear)
        {
            for (int i = front; i <= rear; i++)
                System.out.println(queue[i]);
        }
        else
        {
            for (int i = front; i < max_size; i++)
                System.out.println(queue[i]);

            for (int i = 0; i <= rear; i++)
                System.out.println(queue[i]);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter queue size: ");
        int size = sc.nextInt();

        C_Queue q = new C_Queue(size);

        while (true)
        {
            System.out.println("\n1.Enqueue");
            System.out.println("2.Dequeue");
            System.out.println("3.Peek");
            System.out.println("4.Display");
            System.out.println("5.Exit");

            int ch = sc.nextInt();

            if (ch == 1)
            {
                System.out.print("Enter element to insert: ");
                q.enqueue(sc.nextInt());
            }

            if (ch == 2)
                q.dequeue();

            if (ch == 3)
                q.peek();

            if (ch == 4)
                q.display();

            if (ch == 5)
                System.exit(0);

            if (ch < 1 || ch > 5)
                System.out.println("Invalid choice");
        }
    }
}
