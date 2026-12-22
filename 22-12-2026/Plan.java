
class Plan {
    String name, plan;
    int days;
    double amount;

    Plan(String n, int d, String p) {
        name = n;
        days = d;
        plan = p;

        if (plan.equals("Basic"))
            amount = days * 80;
        else
            amount = days * 120;
    }

    void display() {
        System.out.println(name + " : " + amount);
    }
}

public class Test {
    public static void main(String[] args) {

        Plan s1 = new Plan("Arun", 7, "Basic");
        Plan s2 = new Plan("Meera", 10, "Basic");
        Plan s3 = new Plan("Ravi", 20, "Premium");

        s1.display();
        s2.display();
        s3.display();

        System.out.println("Highest Payer: " + s3.name);
    }
}
