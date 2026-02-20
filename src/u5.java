import java.util.Stack;
public class u5 {
    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - UC5");
        System.out.println("--------------------------------");
        String input = "madam";
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }
        boolean isPalindrome = true;
        for (int i = 0; i < input.length(); i++) {
            char poppedChar = stack.pop();
            if (input.charAt(i) != poppedChar) {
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