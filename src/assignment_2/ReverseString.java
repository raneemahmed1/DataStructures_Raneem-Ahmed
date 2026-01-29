package assignment_2;


import java.util.Stack;

public class ReverseString {
    // Question 1: Reverse a string using a stack
    public static String reverseString(String str) {
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            stack.push(c);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        String original = "Hello World";
        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reverseString(original));
    }
}
