import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        // Predefined list of registered users
        String[] registeredUsers = {"jai", "palak", "ironorion"};

        Scanner scanner = new Scanner(System.in);

        // Ask for username
        System.out.print("Enter your name to login: ");
        String username = scanner.nextLine();

        // Check if the entered name is in the registered list
        boolean isValidUser = false;
        for (String user : registeredUsers) {
            if (user.equalsIgnoreCase(username)) {
                isValidUser = true;
                break;
            }
        }

        // Greet or reject
        if (isValidUser) {
            System.out.println("bhag yaha se, " + username + "!");
        } else {
            System.out.println("Login failed. User not recognized.");
        }

        scanner.close();
    }
}

    

