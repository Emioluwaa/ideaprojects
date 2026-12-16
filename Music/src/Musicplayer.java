public class Musicplayer {
    private boolean isOn = false;
    private boolean playing = false;

    public boolean checkPowerStatus() {
        return isOn;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
        playing = false;
    }

    public void pressPlayButton() {
        if (isOn) {
            playing = true;
        }
    }

    public void pressPauseButton() {
        if (isOn) {
            playing = false;
        }
    }

    public boolean isPlaying() {
        return playing;
    }
}
