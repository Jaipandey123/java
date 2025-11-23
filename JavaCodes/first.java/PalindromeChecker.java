public class PalindromeChecker {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a word or phrase as a command-line argument.");
            return;
        }

        // Combine all arguments in case the input has spaces
        String input = String.join(" ", args);

        // Clean and normalize input
        String cleanedInput = input.replaceAll("[\\W_]", "").toLowerCase();
        String reversed = new StringBuilder(cleanedInput).reverse().toString();

        if (cleanedInput.equals(reversed)) {
            System.out.println("✅ '" + input + "' is a palindrome.");
        } else {
            System.out.println("❌ '" + input + "' is not a palindrome.");
        }
    }
}

