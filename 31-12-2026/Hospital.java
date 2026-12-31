import java.util.Scanner;

class Hospital {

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
        System.out.println("Emergency Patient Registered Successfully");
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

        System.out.println("Patient Registered Successfully");
    }

    static void delete(int id) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id)
            temp = temp.next;

        if (temp.next == null)
            System.out.println("Patient Not Found");
        else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    static void search(int id) {
        Node temp = head;
        int pos = 1;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + pos);
                return;
            }

            temp = temp.next;
            pos++;
        }

        System.out.println("Patient Not Found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        System.out.println("Current Patient Queue:");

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
            System.out.println("\n1.Emergency Registration");
            System.out.println("2.Normal Registration");
            System.out.println("3.Patient Discharge");
            System.out.println("4.Search Patient");
            System.out.println("5.Display Queue");
            System.out.println("6.Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            if (ch == 6) {
                System.out.println("Thank You!");
                break;
            }

            if (ch >= 1 && ch <= 4) {
                System.out.print("Enter Patient ID: ");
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
  