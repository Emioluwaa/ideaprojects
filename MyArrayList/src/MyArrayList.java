import java.util.Arrays;

public class MyArrayList {
    private int[] array = new int[10];
    private int num = 0;

    public boolean isEmpty() {
        return num == 0;
    }

    public int size() {
        return num;
    }

    public void add(int val) {
        if (num == array.length) {
            array = Arrays.copyOf(array, array.length * 2);
        }
        array[num++] = val;
    }

    public int get(int idx) {
        check(idx);
        return array[idx];
    }

    public void remove(int number) {
        check(number);
        int val = array[number];
        System.arraycopy(array, number + 1, array, number, num - number - 1);
        num--;
    }

    private void check(int number) {
        if (number < 0 || number >= num) {
            throw new IndexOutOfBoundsException();
        }
    }
}
