public class StringFunctions {
    public static void main(String[] args) {
        String str = "HelloWorld";

        System.out.println("Length: " + str.length());
        System.out.println("Char at 4: " + str.charAt(4));
        System.out.println("Index of 'o': " + str.indexOf('o'));
        System.out.println("Last index of 'o': " + str.lastIndexOf('o'));
        System.out.println("Replace 'o' with 'a': " + str.replace('o', 'a'));
        System.out.println("Append 'Java': " + str.concat("Java"));
    }
}