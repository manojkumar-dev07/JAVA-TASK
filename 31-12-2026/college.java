import java.util.Scanner;

class college {

    static class Node {
        int id;
        Node next;

        Node(int id) {
            this.id = id;
            next = null;
        }
    }

    static Node head = null;

    static void insertBegin(int id) {
        Node n = new Node(id);
        n.next = head;
        head = n;
        System.out.println("Student Registered Successfully");
    }

    static void insertEnd(int id) {
        Node n = new Node(id);

        if (head == null) {
            head = n;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = n;
        }

        System.out.println("Student Registered Successfully");
    }

    static void delete(int id) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id)
            temp = temp.next;

        if (temp.next == null)
            System.out.println("Registration ID Not Found");
        else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }

    static void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Registration ID " + id + " Found");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Registration ID Not Found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        System.out.println("Registered Students:");
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Beginning 2.End");
            System.out.println("3.Delete 4.Search");
            System.out.println("5.Display 6.Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            if (ch == 6) {
                System.out.println("Thank You!");
                break;
            }

            if (ch >= 1 && ch <= 4) {
                System.out.print("Enter Registration ID: ");
                int id = sc.nextInt();

                if (ch == 1) insertBegin(id);
                else if (ch == 2) insertEnd(id);
                else if (ch == 3) delete(id);
                else search(id);
            }
            else if (ch == 5) display();
            else System.out.println("Invalid Choice");
        }
    }
}

