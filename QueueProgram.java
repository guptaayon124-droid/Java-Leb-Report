public class QueueProgram {

    static int[] queue = new int[5];
    static int front = 0;
    static int size = 0;

    static void enqueue(int value) {

        if (size == queue.length) {
            System.out.println("Queue is Full");
            return;
        }

        int rear = (front + size) % queue.length;
        queue[rear] = value;
        size++;

        System.out.println(value + " Inserted");
    }

    static void dequeue() {

        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println(queue[front] + " Removed");

        front = (front + 1) % queue.length;
        size--;
    }

    static void display() {

        for (int i = 0; i < size; i++) {
            System.out.println(
                queue[(front + i) % queue.length]);
        }
    }

    public static void main(String[] args) {

        enqueue(10);
        enqueue(20);
        enqueue(30);

        System.out.println("Queue Elements:");
        display();

        dequeue();

        System.out.println("After Deletion:");
        display();
    }
}