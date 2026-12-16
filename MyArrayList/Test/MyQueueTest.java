import org.junit.Test;
import static org.junit.Assert.*;

public class MyQueueTest {

    @Test
    public void testNewQueueIsEmpty() {
        MyQueue queue = new MyQueue(5);
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    public void testQueueIsNotEmptyAfterEnqueue() {
        MyQueue queue = new MyQueue(5);
        queue.add("Apple");
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
    }

    @Test
    public void testQueueIsEmptyAfterEnqueueAndDequeue() {
        MyQueue queue = new MyQueue(5);
        queue.add("Apple");
        assertEquals("Apple", queue.remove());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testFirstInFirstOutOrder() {
        MyQueue queue = new MyQueue(5);
        queue.add("Fatimah");
        queue.add("hasley");
        queue.add("Emi");

        assertEquals("Fatimah", queue.peek());
        assertEquals("Fatimah", queue.remove());
        assertEquals("hasley", queue.remove());
        assertEquals("Emi", queue.remove());
    }

    @Test
    public void testDequeueEmptyQueueThrowsException() {
        MyQueue queue = new MyQueue(5);
        assertThrows(IllegalStateException.class, queue::remove);
    }

    @Test
    public void testEnqueueFullQueueThrowsException() {
        MyQueue queue = new MyQueue(2);
        queue.add("a");
        queue.add("b");
        assertThrows(IllegalStateException.class, () -> queue.add("C"));
    }

    @Test
    public void testNegativeCapacityThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new MyQueue(-1));
    }
}
