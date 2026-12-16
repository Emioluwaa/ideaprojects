public class Television {
    private boolean on;
    private int volume;
    private int channel;

    private static final int MIN_CHANNEL = 1;
    private static final int MAX_CHANNEL = 99;

    public Television() {
        this.on = false;
        this.volume = 10;
        this.channel = 1;
    }

    public void turnOff() {
        this.on = false;
    }

    public void turnOn() {
        this.on = true;
    }

    public boolean isOn() {
        return this.on;
    }

    public void increaseVolumeByOne() {
        this.volume++;
    }

    public void decreaseVolumeByOne() {
        this.volume--;
    }

    public int getVolume() {
        return this.volume;
    }

    public void nextChannel() {
        if (this.channel < MAX_CHANNEL) {
            this.channel++;
        } else {
            this.channel = MIN_CHANNEL;
        }
    }

    public void previousChannel() {
        if (this.channel > MIN_CHANNEL) {
            this.channel--;
        } else {
            this.channel = MAX_CHANNEL;
        }
    }

    public int getChannel() {
        return this.channel;
    }



}