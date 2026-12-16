import org.junit.Test;

import static org.junit.Assert.*;


public class MyBikeTest{

    @Test
    public void TestThatBikeIsNewAndOff() {
        MyBike bike = new MyBike();
        bike.isOff();

        assertTrue(bike.isOff());
    }

    @Test
    public void TestThatBikeIsOff_ItIsTurnedOn_ItIsOn()  {
        MyBike bike = new MyBike();
        bike.isOff();

        assertTrue(bike.isOn());
    }

    @Test
    public void TestThatBikeIsOn_ItCanAccelerateToGearOne() {
        MyBike bike = new MyBike();
        bike.isOn();

        assertEquals(true, bike.isOn());
    }

    @Test
    public void TestThatBikeIsOn_ItCanAccelerateToGearTwo() {
        MyBike bike = new MyBike();
        bike.isOn();

        assertEquals(true, bike.isOn());;
    }

    @Test
    public void TestThatBikeIsOn_ItCanAccelerateToGearThree() {
        MyBike bike = new MyBike();
        bike.isOn();
        assertEquals(true, .isOn());
    }

}

