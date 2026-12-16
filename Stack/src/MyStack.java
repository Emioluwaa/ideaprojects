public class MyStack {
    private int[] stackArray;
    private int top;
    private int capacity;

    public MyStack(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        capacity = size;
        stackArray = new int[capacity];
        top = -1;
    }

    public void push(int num) {
        if (top == capacity - 1) {
            throw new IllegalStateException("Stack Overflow: Stack is full");
        }
        top++;
        stackArray[top] = num;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack Underflow: Stack is empty");
        }
        int num = stackArray[top];
        top--;
        return num;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isNotEmpty() {
        return !isEmpty();
    }
}
