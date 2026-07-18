// Gradable Interface
interface Gradable {
    String calculateGrade();
}

// Person Class
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void introduce(){
        System.out.println("I am" + name):
    }
}

// Student Class
class Student extends Person implements Gradable {
    int marks;

    Student(String name, int marks) {
        super(name);
        this.marks = marks;
    }

    @Override
    public String calculateGrade() {
        if (marks >= 90)
            return"A";
        else if (marks >= 80)
            return"B";
        else if (marks >= 70)
            return"C";
        else if (marks >= 60)
            return"D";
        else
            System.out.println("Grade: F");
    }
}

// Teacher Class
class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    void introduce() {
        System.out.println("Teacher: " + name + ", Age: " + age + ", Subject: " + subject);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        // Person array holding Student and Teacher objects
        Person[] people = {
            new Student("Rahul", 20, 95),
            new Teacher("Sharma", 45, "Mathematics"),
            new Student("Priya", 19, 78),
            new Teacher("Anita", 38, "Science")
        };

        // Same line of code, different output (Polymorphism)
        for (Person p : people) {
            p.introduce();

            // Call calculateGrade() only for Student objects
            if (p instanceof Gradable) {
                ((Gradable) p).calculateGrade();
            }

            System.out.println();
        }
    }
}