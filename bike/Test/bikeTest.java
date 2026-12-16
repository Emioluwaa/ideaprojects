import org.junit.Test;

import static org.junit.Assert.*;


public class bikeTest{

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
        assertEquals("On", MyBike.isOff());
        assertTrue(bike.isOn());
    }
}
