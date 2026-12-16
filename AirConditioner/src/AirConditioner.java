public class AirConditioner {

    private boolean power;
    private int temperature = 16;

   

    public int checkTemperature() {
        return temperature;
    }


    public void turnOn() {
        power = true;
    }

    public void turnOff() {
        power = false;
    }


    public void increaseTemperature(int number) {

        if (number <= 30){
            temperature = temperature + number;
        } else {
            temperature = 30;
        }
    }

    public void decreaseTemperature(int number) {
        int decrease = temperature - 16;
        if (number <= decrease){
            temperature = temperature - number;
        }else {
            temperature = 16;
        }
    }

    public boolean checkPowerStatus() {
        return false;
    }
}


