import java.util.*;

// Strategy interface
interface PalindromeStrategy {
    boolean isPalindrome(String text);
}

// Stack-based implementation
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) stack.push(c);
        for (char c : text.toCharArray()) {
            if (stack.pop() != c) return false;
        }
        return true;
    }
}

// Deque-based implementation
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : text.toCharArray()) deque.addLast(c);
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }
}

// Recursive implementation
class RecursiveStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        return isPalindromeRecursive(text, 0, text.length() - 1);
    }

    private boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) return true;
        if (text.charAt(start) != text.charAt(end)) return false;
        return isPalindromeRecursive(text, start + 1, end - 1);
    }
}

// Context class
class PalindromeChecker {
    private PalindromeStrategy strategy;
    public PalindromeChecker(PalindromeStrategy strategy) { this.strategy = strategy; }
    public void setStrategy(PalindromeStrategy strategy) { this.strategy = strategy; }
    public boolean check(String text) { return strategy.isPalindrome(text); }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {

        String input = "A man a plan a canal Panama";  // Test string

        // List of strategies
        Map<String, PalindromeStrategy> strategies = Map.of(
                "StackStrategy", new StackStrategy(),
                "DequeStrategy", new DequeStrategy(),
                "RecursiveStrategy", new RecursiveStrategy()
        );

        // Run all strategies and measure time
        for (Map.Entry<String, PalindromeStrategy> entry : strategies.entrySet()) {
            String name = entry.getKey();
            PalindromeChecker checker = new PalindromeChecker(entry.getValue());

            long startTime = System.nanoTime();
            boolean result = checker.check(input);
            long endTime = System.nanoTime();

            System.out.println(name + ": " + (result ? "Palindrome" : "Not Palindrome") +
                    " | Time taken: " + (endTime - startTime) + " ns");
        }
    }
}