import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Scanner;

public class BalancedParentheses {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a parentheses string: ");
        String input = scanner.nextLine();
        scanner.close();

        boolean result = isBalanced(input);

        if (result) {
            System.out.println("Parentheses are BALANCED and paired.");
        } else {
            System.out.println("Parentheses are NOT balanced or paired.");
        }
    }
    public static boolean isBalanced(String str) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : str.toCharArray()) {
           
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            else if (c == ')' || c == ']' || c == '}') {
                号
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
              
                if (!isMatching(top, c)) {
                    return false;
                }
            }
        }
      
        return stack.isEmpty();
    }

    
    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }
}
