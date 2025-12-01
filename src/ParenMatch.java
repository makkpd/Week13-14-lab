import java.util.*;
import java.util.Scanner;

public class ParenMatch {
    public static void main(String[] args) {

        Stack<Character> s = new Stack<>();
        String line;
        Scanner scan = new Scanner(System.in);

        System.out.println("\nParenthesis Matching");
        System.out.print("Enter a parenthesized expression: ");
        line = scan.nextLine();

        boolean error = false;
        int errorIndex = -1;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '(') {
                s.push(ch);
            } else if (ch == ')') {
                if (s.isEmpty()) {
                    error = true;
                    errorIndex = i;
                    break;
                } else {
                    s.pop();
                }
            }
        }

        if (!error && s.isEmpty()) {
            System.out.println("Parentheses match!");
        } else if (error) {
            System.out.println("Too many RIGHT parentheses.");
            System.out.println("Error before: " + line.substring(0, errorIndex + 1));
        } else {
            System.out.println("Too many LEFT parentheses.");
            System.out.println("Unmatched prefix: " + line);
        }
    }
}
