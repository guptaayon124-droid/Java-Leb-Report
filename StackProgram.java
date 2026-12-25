public class StackProgram {

    static int[] stack = new int[5];
    static int top = -1;

    static void push(int value) {
        if (top == 4) {
            System.out.println("Stack Overflow");
        } else {
            stack[++top] = value;
            System.out.println(value + " Inserted");
        }
    }

    static void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println(stack[top--] + " Removed");
        }
    }

    static void display() {
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {

        push(10);
        push(20);
        push(30);

        System.out.println("Stack Elements:");
        display();

        pop();

        System.out.println("After Pop:");
        display();
    }
}
