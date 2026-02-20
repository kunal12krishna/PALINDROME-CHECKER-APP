public class u3 {
    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - UC3");
        System.out.println("--------------------------------");
        String original = "level";
        String reversed = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }
        System.out.println("Original String : " + original);
        System.out.println("Reversed String : " + reversed);
        if (original.equals(reversed)) {
            System.out.println("Result: The string is a Palindrome.");
        } else {
            System.out.println("Result: The string is NOT a Palindrome.");
        }
        System.out.println("\nProgram executed successfully.");
    }
}