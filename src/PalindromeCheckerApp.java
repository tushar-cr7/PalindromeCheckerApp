public class PalindromeCheckerApp {

    // Recursive method to check palindrome
    public static boolean isPalindrome(String str, int start, int end) {
        if (start >= end) {  // Base condition
            return true;
        }

        if (str.charAt(start) != str.charAt(end)) {  // Mismatch
            return false;
        }

        return isPalindrome(str, start + 1, end - 1);  // Move towards center
    }

    public static void main(String[] args) {
        String input = "A man a plan a canal Panama";

        // Normalize: remove spaces and convert to lowercase
        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        boolean result = isPalindrome(normalized, 0, normalized.length() - 1);

        if (result) {
            System.out.println("\"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("\"" + input + "\" is NOT a Palindrome.");
        }
    }
}