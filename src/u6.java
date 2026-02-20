import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
public class u6 {
    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - UC6");
        System.out.println("--------------------------------");
        String input = "racecar";
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            stack.push(ch);
            queue.add(ch);
        }
        boolean isPalindrome = true;
        for (int i = 0; i < input.length(); i++) {
            char fromQueue = queue.remove();
            char fromStack = stack.pop();
            if (fromQueue != fromStack) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println("Input String : " + input);
        if (isPalindrome) {
            System.out.println("Result: The string is a Palindrome.");
        } else {
            System.out.println("Result: The string is NOT a Palindrome.");
        }
        System.out.println("\nProgram executed successfully.");
    }
}