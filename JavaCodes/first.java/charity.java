import java.util.Scanner;
public class charity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the days");
        int n = sc.nextInt();
        int total = 0;
        for(int i = 1; i <= n; i++){
            total += (i * i);
        }
        System.out.println("the total charity is " + total);
        sc.close();


        
     
    }
    
}
