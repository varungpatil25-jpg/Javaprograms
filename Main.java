
class Person {
    String name;
    String className;

    public Person(String name, String className) {
        this.name = name;
        this.className = className;

        System.out.println("Name = " + this.name);
        System.out.println("Class = " + this.className);
    }
}

class Student extends Person {
    String branch;
    int rollNo;

    public Student(String name, String className, String branch, int rollNo) {
        super(name, className);

        this.branch = branch;
        this.rollNo = rollNo;

        System.out.println("Branch = " + this.branch);
        System.out.println("Roll No = " + this.rollNo);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(
            "Varun",
            "Third Year",
            "Computer Engineering",
            101
        );
    }
}