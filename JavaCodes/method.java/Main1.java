class StaticMethodVar {
    static int a = 0;
    static void increment() {
        a++;
        System.out.println("Count: " + a);
    }
}

public class Main1 {
    public static void main(String[] args) {
        Counter.increment(); 
        Counter.increment(); 
        Counter.increment(); 
    }
}
