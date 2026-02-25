import java.util.*;

// Strategy interface
interface PalindromeStrategy {
    boolean isPalindrome(String text);
}

// Strategy using Stack
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }
        for (char c : text.toCharArray()) {
            if (stack.pop() != c) {
                return false;
            }
        }
        return true;
    }
}

// Strategy using Deque
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }
}

// Context class
class PalindromeChecker {
    private PalindromeStrategy strategy;

    // Inject strategy dynamically
    public PalindromeChecker(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean check(String text) {
        return strategy.isPalindrome(text);
    }
}

// Application
public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String input = "A man a plan a canal Panama";

        // Choose strategy at runtime
        PalindromeChecker checker = new PalindromeChecker(new StackStrategy());

        System.out.println("Using StackStrategy: " + (checker.check(input) ? "Palindrome" : "Not Palindrome"));

        // Switch to DequeStrategy dynamically
        checker.setStrategy(new DequeStrategy());
        System.out.println("Using DequeStrategy: " + (checker.check(input) ? "Palindrome" : "Not Palindrome"));
    }
}