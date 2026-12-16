import org.junit.Test;

import static org.junit.Assert.*;


public class TelevisionTest {

    @Test
    public void Test_ThatTelevisionIsOff() {
        Television television = new Television();
        television.turnOff();
        assertFalse(television.isOn());
    }

    @Test
    public void Test_That_TelevisionIsOff_ItIsTurnedOn() {
        Television television = new Television();
        television.turnOn();
        assertTrue(television.isOn());
    }

    @Test
    public void Test_IfVolumeIsIncreasedItIncreases() {
        Television television = new Television();
        int initialVolume = television.getVolume();

        television.increaseVolumeByOne();
        assertEquals(initialVolume + 1, television.getVolume());
    }

    @Test
    public void Test_IfVolumeIsDecreased() {
        Television television = new Television();
        int initialVolume = television.getVolume();

        television.decreaseVolumeByOne();
        assertEquals(initialVolume - 1, television.getVolume());
    }


    @Test
    public void Test_NextChannel() {
        Television television = new Television();
        assertEquals(1, television.getChannel());

        television.nextChannel();
        assertEquals(2, television.getChannel());
    }

    @Test
    public void Test_PreviousChannelWithWrapAround() {
        Television television = new Television();
        assertEquals(1, television.getChannel());

        television.previousChannel();television.previousChannel();television.previousChannel();
        assertEquals(97, television.getChannel());
    }
}