
//Multiple Inheritance using Abstract class

class Person {
    String name;

    // Static variable
    static String college = "ABC College";

    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    int rollNo;

    Student(String name, int rollNo) {
        super(name);
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("College: " + college);
        System.out.println("-------------------");
    }
}

class Result extends Student {
    int result;

    Result(String name, int rollNo, int result) {
        super(name, rollNo);
        this.result = result;
    }

    // Display method in Result class
    void displayResult() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("College: " + college);
        System.out.println("Result: " + result);
        System.out.println("-------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 101);
        Student s2 = new Student("Priya", 102);

        s1.display();
        s2.display();

        // Changing static variable
        Student.college = "XYZ College";

        System.out.println("After changing static variable:");

        s1.display();
        s2.display();

        // Creating Result objects
        Result r1 = new Result("Amit", 103, 85);
        Result r2 = new Result("Neha", 104, 92);

        System.out.println("Student Results:");

        r1.displayResult();
        r2.displayResult();
    }
}
