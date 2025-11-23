import java.util.Scanner;

public class gym {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter membership type (Monthly/Yearly): ");
        String membershipType = scanner.nextLine();

        System.out.println("\n--- Gym Membership Registration Confirmation ---");
        System.out.println("Name: " + name);
        System.out.println("Selected Membership Plan: " + membershipType);
        System.out.println("Thank you for registering!");

        scanner.close();
    }
}

