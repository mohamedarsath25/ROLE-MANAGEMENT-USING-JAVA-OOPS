import java.util.*;

class User {
    protected int id;
    protected String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void login() {
        System.out.println(name + " logged in successfully.");
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

class Employee extends User {
    private double salary;
    private String role;

    Employee(int id, String name, double salary, String role) {
        super(id, name);
        this.salary = salary;
        this.role = role;
    }

    public void work() {
        System.out.println(name + " is working as " + role);
    }

    public double calculateSalary() {
        return salary;
    }

    public void display() {
        super.display();
        System.out.println("Role: " + role);
        System.out.println("Salary: " + salary);
    }
}

class Student extends User {
    private List<String> courseList;

    Student(int id, String name) {
        super(id, name);
        courseList = new ArrayList<>();
    }

    public void enroll(String course) {
        courseList.add(course);
    }

    public void displayCourses() {
        System.out.println("Courses: " + courseList);
    }

    public void display() {
        super.display();
        displayCourses();
    }
}

class Account {
    private String username;
    private String password;

    Account(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean authenticate(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }
}

public class RoleBasedSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        Account acc = new Account("admin", "1234");

        if (!acc.authenticate(user, pass)) {
            System.out.println("Authentication Failed");
            return;
        }

        System.out.println("Authentication Successful\n");

        System.out.print("Enter Employee ID: ");
        int eid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String ename = sc.nextLine();

        System.out.print("Enter Employee Role: ");
        String role = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        Employee emp = new Employee(eid, ename, salary, role);

        emp.login();
        emp.display();
        emp.work();
        System.out.println("Salary: " + emp.calculateSalary());

        System.out.println("-------------------");

        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String sname = sc.nextLine();

        Student stu = new Student(sid, sname);

        stu.login();

        System.out.print("How many courses to enroll: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter course " + i + ": ");
            String course = sc.nextLine();
            stu.enroll(course);
        }

        stu.display();
    }
}