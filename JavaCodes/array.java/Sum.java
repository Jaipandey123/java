import java.util.Scanner;
public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("bhai sahab size enter kariye 'array ka' ");
        int n = sc.nextInt();
        System.out.println("bhai sahab jitne daal sakte hai daliye 'element' ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        System.out.println("mai amitabh bacchan hayisshhh aapka jawab h = " + sum);
    }
    
}
