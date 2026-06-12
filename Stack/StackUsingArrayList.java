package Stack;

import java.util.ArrayList;

public class StackUsingArrayList {

    ArrayList<Integer> stack = new ArrayList<>();

    // PUSH
    void push(int data) {
        stack.add(data);
        System.out.println(data + " pushed");
    }

    // POP
    void pop() {
        if (stack.isEmpty()) {
            System.out.println("Stack Underflow");
        } else {
            int removed = stack.remove(stack.size() - 1);
            System.out.println(removed + " popped");
        }
    }

    // PEEK
    void peek() {
        if (stack.isEmpty()) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top element: " + stack.get(stack.size() - 1));
        }
    }

    // DISPLAY
    void display() {
        if (stack.isEmpty()) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Stack elements:");

            for (int i = stack.size() - 1; i >= 0; i--) {
                System.out.println(stack.get(i));
            }
        }
    }

    public static void main(String[] args) {

        StackUsingArrayList s = new StackUsingArrayList();

        s.push(10);
        s.push(20);
        s.push(30);

        s.peek();

        s.pop();

        s.display();
    }
}