package Stack;

import java.util.Stack;

public class ReverseStackRecursion {
    // Insert at bottom
    static void insertAtBottom(Stack<Integer> s, int data) {

        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        int top = s.pop();

        insertAtBottom(s, data);

        s.push(top);
    }

    // Reverse stack
    static void reverse(Stack<Integer> s) {

        if (s.isEmpty()) {
            return;
        }

        int top = s.pop();

        reverse(s);

        insertAtBottom(s, top);
    }

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Original Stack: " + s);

        reverse(s);

        System.out.println("Reversed Stack: " + s);
    }
    
}
