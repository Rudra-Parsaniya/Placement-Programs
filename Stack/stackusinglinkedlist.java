package Stack;

public class stackusinglinkedlist {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top = null;

    // PUSH
    void push(int data) {
        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;

        System.out.println(data + " pushed");
    }

    // POP
    void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println(top.data + " popped");
            top = top.next;
        }
    }

    // PEEK
    void peek() {
        if (top == null) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top element: " + top.data);
        }
    }

    // DISPLAY
    void display() {
        if (top == null) {
            System.out.println("Stack is Empty");
        } else {
            Node temp = top;

            System.out.println("Stack elements:");

            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {

        stackusinglinkedlist s = new stackusinglinkedlist();

        s.push(10);
        s.push(20);
        s.push(30);

        s.peek();

        s.pop();

        s.display();
    }
}