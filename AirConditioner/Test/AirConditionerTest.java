import org.junit.Test;

import static org.junit.Assert.*;


public class AirConditionerTest {
    @Test
    public void ThatTestAirConditionIsOff_ITurnedOn_ItIsOn() {
        AirConditioner airConditioner = new AirConditioner();

        assertFalse(airConditioner.checkPowerStatus());

        airConditioner.turnOn();
        assertTrue(airConditioner.checkPowerStatus());

    }

    @Test
    public void ThatTestAirConditionIsOff_ITurnedOn_ItIsOff() {
        AirConditioner airConditioner = new AirConditioner();


        airConditioner.turnOn();
        assertTrue(airConditioner.checkPowerStatus());

        airConditioner.turnOff();
        assertFalse(airConditioner.checkPowerStatus());
    }

    @Test
    public void ThatTestAirConditionIsOff_ITurnedOn_ItIsOnAndOff_WhenIIncreaseTemperature_ItShouldIncrease() {
        AirConditioner airConditioner = new AirConditioner();

        assertFalse(airConditioner.checkPowerStatus());

        airConditioner.turnOn();
        assertTrue(airConditioner.checkPowerStatus());


        airConditioner.increaseTemperature(6);
        assertEquals(22, airConditioner.checkTemperature());
    }

    @Test
    public void ThatTestAirConditionerIsOff_ITurnedOn_ItIsOffAnd_WhenIIncreaseTemperature_ItShouldIncrease_WhenIDecreaseTemperature_ItShouldDecrease() {
        AirConditioner airConditioner = new AirConditioner();

        airConditioner.turnOn();
        assertTrue(airConditioner.checkPowerStatus());


        airConditioner.increaseTemperature(10);
        assertEquals(26, airConditioner.checkTemperature());

        airConditioner.decreaseTemperature(6);
        assertEquals(20, airConditioner.checkTemperature());
    }

    @Test
    public void ThatTestAirConditionerIsOff_ITurnedOn_ItIsOffAnd_WhenIIncreaseTemperature_ItShouldIncrease() {
        AirConditioner airConditioner = new AirConditioner();

        airConditioner.turnOn();
        assertTrue(airConditioner.checkPowerStatus());


        airConditioner.increaseTemperature(33);
        assertEquals(30, airConditioner.checkTemperature());

    }

    @Test
    public void ThatTestAirConditionerIsOff_ITurnedOn_ItIsOffAndWhenIDecreaseTemperature_ItShouldDecrease() {
        AirConditioner airConditioner = new AirConditioner();

        airConditioner.turnOn();
        assertTrue(airConditioner.checkPowerStatus());


        airConditioner.decreaseTemperature(6);
        assertEquals(16, airConditioner.checkTemperature());
    }
}