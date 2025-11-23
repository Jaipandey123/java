import java.util.Scanner;
public class Large {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("GURU JI SIZE BATAIYE ARRAY KA");
        int n = sc.nextInt();
        System.out.println("GURUJI ELEMENT LIKH DO");
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            int largest = 0;
            for( i = 1; i < n; i++){
                if(arr[i] > largest)
                largest = arr[i];
            }
            System.out.println(largest);
        }
    }
    
}
