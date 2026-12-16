public class MyQueue {
    private final String[] array;
    private int front = 0;
    private int rear = 0;

    public MyQueue(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        array = new String[size];
    }

    public boolean isEmpty() {
        return front == rear;
    }

    public int size() {
        return rear - front;
    }

    public void add(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Cannot enqueue null");
        }
        if (rear == array.length) {
            throw new IllegalStateException("Queue Overflow: Queue is full");
        }
        array[rear++] = value;
    }

    public String remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue Underflow: Queue is empty");
        }
        String value = array[front];
        array[front++] = null;
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return array[front];
    }
}
