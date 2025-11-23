import java.util.Scanner;
class BankAccount{
    Scanner sc = new Scanner(System.in);
    int deposit = sc.nextInt();

    double balance = 10000;
    void deposit(int amount){
        balance += amount;
        ShowBalance();
    }
    void withDraw(int amount){
        balance -= amount;
        ShowBalance();

    }
    void ShowBalance()
    {
        System.out.println(balance);
    }
}
    

public class Ba{
            public static void main(String[] args){
            BankAccount acc = new BankAccount();
            acc.deposit(1000);
            acc.withDraw(123);
        }
    }


