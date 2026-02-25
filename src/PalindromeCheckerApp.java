// Class that encapsulates palindrome checking logic
class PalindromeChecker {

    private String text;

    // Constructor
    public PalindromeChecker(String text) {
        // Normalize string: remove spaces, ignore case
        this.text = text.replaceAll("\\s+", "").toLowerCase();
    }

    // Public method to check if text is a palindrome
    public boolean checkPalindrome() {
        return isPalindrome(0, text.length() - 1);
    }

    // Private recursive method
    private boolean isPalindrome(int start, int end) {
        if (start >= end) {  // Base condition
            return true;
        }
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return isPalindrome(start + 1, end - 1);
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String input = "A man a plan a canal Panama";

        // Create checker instance
        PalindromeChecker checker = new PalindromeChecker(input);

        // Check and print result
        if (checker.checkPalindrome()) {
            System.out.println("\"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("\"" + input + "\" is NOT a Palindrome.");
        }
    }
}