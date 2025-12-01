import java.util.*;
import static java.lang.Math.*;

public class Evaluate {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Stack<String> ops = new Stack<>();
        Stack<Double> vals = new Stack<>();

        while (scan.hasNext()) {
            String token = scan.next();

            if (token.equals("(")) {
                // ignore
            } 
            else if (token.equals("+") || token.equals("-") || 
                     token.equals("*") || token.equals("/") || 
                     token.equals("sqrt")) {
                ops.push(token);
            } 
            else if (token.equals(")")) {
                String op = ops.pop();
                double v = vals.pop();

                if (op.equals("+"))       v = vals.pop() + v;
                else if (op.equals("-"))  v = vals.pop() - v;
                else if (op.equals("*"))  v = vals.pop() * v;
                else if (op.equals("/"))  v = vals.pop() / v;
                else if (op.equals("sqrt")) v = sqrt(v);

                vals.push(v);
            } 
            else {
                vals.push(Double.parseDouble(token));
            }
        }

        System.out.println(vals.pop());
    }
}
