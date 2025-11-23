import java.util.Scanner;

public class manage {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner scanner = new Scanner(System.in);

        // Taking inputs
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your CGPA: ");
        double cgpa = scanner.nextDouble();

        // Clear the newline left by nextDouble before reading a string again
        scanner.nextLine();

        System.out.print("Enter your grade: ");
        String grade = scanner.nextLine();

        // Printing the entered values
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Grade: " + grade);

        // Close the scanner
        scanner.close();
    }
}
