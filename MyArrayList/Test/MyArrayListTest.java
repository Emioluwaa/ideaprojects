import org.junit.Test;
import static org.junit.Assert.*;

public class MyArrayListTest {

    @Test
    public void TestThatNewListIsEmpty() {
        MyArrayList list = new MyArrayList();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void TestThatListIsNotEmptyAfterAdd() {
        MyArrayList list = new MyArrayList();
        list.add(10);

        assertFalse(list.isEmpty());
        assertEquals(1, list.size());
    }

    @Test
    public void TestThatListIsEmptyAfterRemove() {
        MyArrayList list = new MyArrayList();

        list.add(10);

        list.remove(0);

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void TestAddAndGetReturnsCorrectElement() {
        MyArrayList list = new MyArrayList();
        list.add(20);
        list.add(30);
        assertEquals(20, list.get(0));
        assertEquals(30, list.get(1));
    }

    @Test
    public void testListResizesAutomaticallyBeyondInitialCapacity() {
        MyArrayList list = new MyArrayList();
        for (int i = 0; i < 15; i++) {
            list.add(i);
        }
        assertEquals(15, list.size());
        assertEquals(14, list.get(14));
    }

    @Test
    public void TestRemoveFromEmptyListThrowsException() {
        MyArrayList list = new MyArrayList();
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
    }

    @Test
    public void TestGetWithNegativeIndexThrowsException() {
        MyArrayList list = new MyArrayList();
        list.add(5);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    public void TestThatOutOfBoundsThrowsException() {
        MyArrayList list = new MyArrayList();
        list.add(5);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }
}
