public class MyBike {

    public boolean isOff() {
        return true;
    }

    public boolean isOn() {
        return true;
    }

    public int getSpeed() {
        if (speed >= 0 && speed < 20) {
            return 1;
        }
        else if (speed >= 21 && speed < 30) {
            return 2;
        }
        else if (speed >= 30 && speed < 40) {
            return 3;
        }
        return 4;
    }
}
