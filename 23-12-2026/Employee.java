import java.util.Scanner;
class Employee {
    private String name;
    private String id;
    private double basicSalary;

    Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.basicSalary = salary;
    }

    String getName() {
        return name;
    }

    String getId() {
        return id;
    }

    double getBasicSalary() {
        return basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {
    protected double allowance;

    Developer(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.allowance = allowance;
    }

    double calculateSalary() {
        return getBasicSalary() + allowance;
    }
}

class JavaDeveloper extends Developer {
    private String skill;
    private double bonus;

    JavaDeveloper(String name, String id, double salary,
                  double allowance, String skill, double bonus) {

        super(name, id, salary, allowance);
        this.skill = skill;
        this.bonus = bonus;
    }
    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)allowance);
        System.out.println("Skill Level: " + skill);
        System.out.println("Java Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)(calculateSalary() + bonus));
    }
}

class PythonDeveloper extends Developer {
    private double bonus;

    PythonDeveloper(String name, String id, double salary,
                    double allowance, double bonus) {

        super(name, id, salary, allowance);
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)allowance);
        System.out.println("Python Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)(calculateSalary() + bonus));
    }
}

class Manager extends Employee {
    private double managementAllowance;

    Manager(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.managementAllowance = allowance;
    }

    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Management Allowance: " + (int)managementAllowance);
        System.out.println("Total Salary: " + (int)(getBasicSalary() + managementAllowance));
    }
}
public class EmployeeSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();

        if (role.equalsIgnoreCase("JavaDeveloper")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();
            sc.nextLine();
            String skill = sc.nextLine();
            double bonus = sc.nextDouble();

            if (salary < 10000 || salary > 500000 ||
                allowance < 0 || bonus < 0 || bonus > 50000 ||
                name.isEmpty() || id.isEmpty()) {
                System.out.println("Invalid Input");
            }
            else {
                JavaDeveloper j = new JavaDeveloper(
                    name, id, salary, allowance, skill, bonus);
                j.display();
            }
        }
        else if (role.equalsIgnoreCase("PythonDeveloper")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();
            double bonus = sc.nextDouble();

            if (salary < 10000 || salary > 500000 ||
                allowance < 0 || bonus < 0 || bonus > 50000 ||
                name.isEmpty() || id.isEmpty()) {
                System.out.println("Invalid Input");
            }
            else {
                PythonDeveloper p = new PythonDeveloper(
                    name, id, salary, allowance, bonus);
                p.display();
            }
        }
        else if (role.equalsIgnoreCase("Manager")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();

            if (salary < 10000 || salary > 500000 ||
                allowance < 0 || name.isEmpty() || id.isEmpty()) {
                System.out.println("Invalid Input");
            }
            else {
                Manager m = new Manager(name, id, salary, allowance);
                m.display();
            }
        }
        else {
            System.out.println("Invalid Role");
        }
        sc.close();
    }
}
