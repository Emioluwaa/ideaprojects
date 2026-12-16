import org.junit.Test;
import static org.junit.Assert.*;

public class MyStackTest {

    @Test
    public void TestThatStackIsEmpty() {
        MyStack stack = new MyStack(5);
        assertTrue(stack.isEmpty());
    }

    @Test
    public void TestThatStackIsNotEmptyAfterPush() {
        MyStack stack = new MyStack(5);
        stack.push(1);
        assertTrue(stack.isNotEmpty());
    }

    @Test
    public void TestThatStackIsEmptyIfPopped() {
        MyStack stack = new MyStack(5);
        stack.push(1);
        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    public void TestPushAndPopOnTwoElementsReturnsCorrectValue() {
        MyStack stack = new MyStack(5);
        stack.push(20);
        assertEquals(20, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void TestPopEmptyStackThrowsException() {
        MyStack stack = new MyStack(5);
        assertThrows(IllegalStateException.class, stack::pop);
    }

    @Test
    public void TestPushFullStackThrowsException() {
        MyStack stack = new MyStack(1);
        stack.push(10);
        assertThrows(IllegalStateException.class, () -> stack.push(20));
    }

    @Test
    public void TestForNegativeCapacityThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new MyStack(-1));
    }
}
