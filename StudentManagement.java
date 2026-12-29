
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> rollNumbers = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter Student Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks: ");
                    int mark = sc.nextInt();

                    if (mark >= 0 && mark <= 100) {
                        rollNumbers.add(roll);
                        names.add(name);
                        marks.add(mark);

                        System.out.println("Student Added Successfully!");
                    } else {
                        System.out.println("Invalid Marks!");
                    }
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("No Students Found!");
                    } else {
                        System.out.println("\nStudent Details:");

                        for (int i = 0; i < names.size(); i++) {
                            System.out.println("Roll No: " + rollNumbers.get(i));
                            System.out.println("Name: " + names.get(i));
                            System.out.println("Marks: " + marks.get(i));
                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    int search = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < rollNumbers.size(); i++) {
                        if (rollNumbers.get(i) == search) {
                            System.out.println("Student Found!");
                            System.out.println("Name: " + names.get(i));
                            System.out.println("Marks: " + marks.get(i));
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
