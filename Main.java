
class Student {
    private String name;
    private int age;

    // Constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Inheritance
class CollegeStudent extends Student {
    CollegeStudent(String name, int age) {
        super(name, age);
    }

    // Polymorphism
    @Override
    void display() {
        System.out.println("Student Details:");
        super.display();
    }
}

public class Main {
    public static void main(String[] args) {

        // Conditions
        int marks = 85;

        if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // Loops
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // Arrays
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Array Elements:");
        for (int n : numbers) {
            System.out.println(n);
        }

        // Object creation
        CollegeStudent s =
            new CollegeStudent("Bhavyasri", 20);

        s.display();

        // Setter
        s.setAge(21);
        System.out.println("Updated Age: " + s.getAge());
    }
}
