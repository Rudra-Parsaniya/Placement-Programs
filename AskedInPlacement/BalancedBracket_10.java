//package AskedInPlacement;

import java.util.Scanner;
import java.util.Stack;

public class BalancedBracket_10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Expression: ");
        String str = sc.nextLine();

        Stack<Character> stack = new Stack<>();

        boolean balanced = true;

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Opening brackets
            if(ch == '(' || ch == '{' || ch == '[') {

                stack.push(ch);
            }

            // Closing brackets
            else if(ch == ')' || ch == '}' || ch == ']') {

                if(stack.isEmpty()) {

                    balanced = false;
                    break;
                }

                char top = stack.pop();

                if((ch == ')' && top != '(') ||
                   (ch == '}' && top != '{') ||
                   (ch == ']' && top != '[')) {

                    balanced = false;
                    break;
                }
            }
        }

        if(!stack.isEmpty()) {
            balanced = false;
        }

        if(balanced)
            System.out.println("Balanced");
        else
            System.out.println("Not Balanced");

        sc.close();
    }
}
