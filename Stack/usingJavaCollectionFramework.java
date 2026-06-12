package Stack;

import java.util.Stack;

public class usingJavaCollectionFramework {
     public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();

        // PUSH
        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println("Stack: " + s);

        // PEEK
        System.out.println("Top element: " + s.peek());

        // POP
        System.out.println(s.pop() + " popped");

        // DISPLAY
        System.out.println("Stack after pop: " + s);
    }
}
