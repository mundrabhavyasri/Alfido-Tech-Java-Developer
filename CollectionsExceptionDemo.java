
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ArrayList
        ArrayList<String> students = new ArrayList<>();
        students.add("Bhavyasri");
        students.add("Ravi");
        students.add("Priya");

        System.out.println("ArrayList:");
        System.out.println(students);

        // HashMap
        HashMap<Integer, String> map = new HashMap<>();
        map.put(101, "Bhavyasri");
        map.put(102, "Ravi");
        map.put(103, "Priya");

        System.out.println("\nHashMap:");
        System.out.println(map);

        // HashSet
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);

        System.out.println("\nHashSet:");
        System.out.println(set);

        // Try-Catch
        try {
            System.out.print("\nEnter a number: ");
            int num = sc.nextInt();

            int result = 100 / num;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        } catch (Exception e) {
            System.out.println("Invalid input!");
        }

        // Custom Exception
        try {
            System.out.print("\nEnter your age: ");
            int age = sc.nextInt();

            if (age < 18) {
                throw new InvalidAgeException(
                    "Age must be 18 or above."
                );
            }

            System.out.println("Valid age!");

        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        sc.close();
    }
}
