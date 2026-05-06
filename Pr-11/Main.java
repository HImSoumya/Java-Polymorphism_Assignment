// 11.
// Create a class Person with method display().
// Override it in Student and add extra fields.
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String course;

    Student(String name, int age, int rollNo, String course) {
        super(name, age);
        this.rollNo = rollNo;
        this.course = course;
    }

    @Override
    void display() {
        System.out.println("--------------------- Student Details");
        super.display();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);  
    }
}

public class Main {
    public static void main(String[] args) {

        Student stud1 = new Student("Soumya RB", 25, 1102, "Java Programming");
        Student stud2 = new Student("Ritik G", 28, 1103, "Python Programming");

        stud1.display();
        stud2.display();
    }
}
