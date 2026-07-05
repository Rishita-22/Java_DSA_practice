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

    // Delete at pos
    static void delete_any() {
        System.out.println("Enter position:");
        int pos = sc.nextInt();

        if (head == null) {
            System.out.println("No data");
            return;
        }

        if (!search_pos(pos)) {
            System.out.println("Position not found");
            return;
        }

        if (pos == 1) {
            System.out.println("Deleted element = " + head.data);
            head = head.next;
            return;
        }

        Node ptr = head;
        int count = 1;

        while (count < pos - 1) {
            ptr = ptr.next;
            count++;
        }

        System.out.println("Deleted element = " + ptr.next.data);
        ptr.next = ptr.next.next;

        System.out.println("Element deleted at position " + pos);
    }
}   // ✅ THIS BRACKET WAS MISSING


class Test {
    public static void main(String[] args) {

        SL.create();
        SL.disp();

        SL.delete_any();
        SL.disp();
    }
}

/* 

o/p-

C:\Users\hp\Desktop\java dsa\Linked_list>java Test
Enter node 1 data:
1
To create new node press y:
y
Enter node 2 data:
2
To create new node press y:
y
Enter node 3 data:
3
To create new node press y:
y
Enter node 4 data:
4
To create new node press y:
y
Enter node 5 data:
5
To create new node press y:
n
Elements are:
1 2 3 4 5
Enter position:
3
Deleted element = 3
Element deleted at position 3
Elements are:
1 2 4 5

*/