import java.util.*;

class Node {
    int data;
    Node next;
}

class SL {

    static Node head = null;
    static Scanner sc = new Scanner(System.in);

    // Create linked list
    static void create() {
        Node cur = null, ptr = null;
        char ch = 'y';
        int c = 0;

        while (ch == 'y') {
            cur = new Node();
            c++;
            System.out.println("Enter node " + c + " data:");
            cur.data = sc.nextInt();
            cur.next = null;

            if (head == null) {
                head = cur;
            } else {
                ptr.next = cur;
            }
            ptr = cur;

            System.out.println("To create new node press y:");
            ch = sc.next().charAt(0);
        }
    }

    // Display linked list
    static void disp() {
        if (head == null) {
            System.out.println("No data");
            return;
        }

        System.out.println("Elements are:");
        Node ptr = head;
        while (ptr != null) {
            System.out.print(ptr.data + " ");
            ptr = ptr.next;
        }
        System.out.println();
    }

    // Search position
    static boolean search_pos(int pos) {
        if (head == null) {
            return false;
        }

        int count = 1;
        Node ptr = head;

        while (ptr != null) {
            if (count == pos) {
                return true;
            }
            ptr = ptr.next;
            count++;
        }
        return false;
    }

    // Insert at position 
    static void insert_any() {
        System.out.println("Enter position:");
        int pos = sc.nextInt();

        System.out.println("Enter element:");
        int ele = sc.nextInt();

        
        if (!search_pos(pos) && pos != 1) {
            System.out.println("Position not found");
            return;
        }

        Node newNode = new Node();
        newNode.data = ele;

        
        if (pos == 1) {
            newNode.next = head;
            head = newNode;
            System.out.println("Inserted at position 1");
            return;
        }

        Node ptr = head;
        int count = 1;

        while (count < pos - 1) {
            ptr = ptr.next;
            count++;
        }

        newNode.next = ptr.next;
        ptr.next = newNode;

        System.out.println("Element inserted at position " + pos);
    }
}

class Test {
    public static void main(String[] args) {

        SL.create();
        SL.disp();

        SL.insert_any();
        SL.disp();
    }
}

/* 

o/p-

C:\Users\hp\Desktop\java dsa\Linked_list>java Test
Enter node 1 data:
4
To create new node press y:
y
Enter node 2 data:
5
To create new node press y:
y
Enter node 3 data:
6
To create new node press y:
y
Enter node 4 data:
7
To create new node press y:
y
Enter node 5 data:
8
To create new node press y:
n
Elements are:
4 5 6 7 8
Enter position:
3
Enter element:
9
Element inserted at position 3
Elements are:
4 5 9 6 7 8

*/