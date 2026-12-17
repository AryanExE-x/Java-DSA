package LAB_ASSIGNMENTS.LabAssignment5;
class QueueOfIntegers {
    private int[] data;
    private int front;
    private int rear;
    private int size;
    QueueOfIntegers(int capacity) {
        data = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }
    public void enqueue(int value) {
        if (size == data.length) {
            System.out.println("Queue is full");
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = value;
        size++;
    }
    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        int value = data[front];
        front = (front + 1) % data.length;
        size--;
        return value;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(data[(front + i) % data.length] + " ");
        }
        System.out.println();
    }
}
public class Program_2_2510110193 {
    public static void main(String[] args) {
        QueueOfIntegers queue = new QueueOfIntegers(5);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        System.out.println("Queue elements:");
        queue.display();
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Queue after deletion:");
        queue.display();
        queue.enqueue(4);
        queue.enqueue(5);
        System.out.println("Final queue:");
        queue.display();
        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}