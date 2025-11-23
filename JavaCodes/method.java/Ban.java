import java.util.Scanner;

class BankAccount {
    double balance = 1000;

    void deposit(int amount) {
        balance += amount;
        showBalance();
    }

    void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("❌ Insufficient Balance!");
        } else {
            balance -= amount;
            showBalance();
        }
    }

    void showBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }
}

public class Ban {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount();

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");
            System.out.print("👉 Enter your choice: ");

            // ✅ check input safety
            if (!sc.hasNextInt()) {
                System.out.println("❌ Please enter a number!");
                sc.next(); // clear invalid input
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    if (sc.hasNextInt()) {
                        int dep = sc.nextInt();
                        acc.deposit(dep);
                    } else {
                        System.out.println("❌ Invalid input! Please enter a number.");
                        sc.next(); // clear
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    if (sc.hasNextInt()) {
                        int wit = sc.nextInt();
                        acc.withdraw(wit);
                    } else {
                        System.out.println("❌ Invalid input! Please enter a number.");
                        sc.next();
                    }
                    break;

                case 3:
                    acc.showBalance();
                    break;

                case 4:
                    System.out.println("✅ Thank you for banking with us!");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice, try again!");
            }
        }
    }
}
