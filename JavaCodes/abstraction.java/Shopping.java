import java.util.Scanner;

class OutOfStockException extends Exception {
    OutOfStockException(String message) {
        super(message);
    }
}

public class Shopping {
    int quantity = 10; 

    void checkProduct(int product) throws OutOfStockException {
        if (product > quantity) {
            throw new OutOfStockException("PRODUCT IS OUT OF STOCK");
        } else {
            System.out.println("Product is available");
        }
    

    public static void main(String[] args) {
        Shopping s = new Shopping();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product quantity to buy: ");
        int product = sc.nextInt();
        sc.close();

        try {
            s.checkProduct(product);
        } 
        catch (OutOfStockException e) {
            System.out.println(e.getMessage());
        }
    }
    }