import org.junit.Test;
import static org.junit.Assert.*;

public class MusicplayerTest {

    @Test
    public void testMusicPlayerStartsOff() {
        Musicplayer musicplayer = new Musicplayer();
        assertFalse(musicplayer.checkPowerStatus());
    }

    @Test
    public void testMusicPlayerIsOff_turnOn_itIsOn() {
        Musicplayer musicplayer = new Musicplayer();
        musicplayer.turnOn();
        assertTrue(musicplayer.checkPowerStatus());
    }

    @Test
    public void testMusicPlayerIsOn_pressPlay_itIsPlaying() {
        Musicplayer musicplayer = new Musicplayer();
        musicplayer.turnOn();
        assertTrue(musicplayer.checkPowerStatus());

        musicplayer.pressPlayButton();
        assertTrue(musicplayer.isPlaying());
    }

    @Test
    public void testMusicPlayerIsPlaying_pressPause_itIsPaused() {
        Musicplayer musicplayer = new Musicplayer();
        musicplayer.turnOn();
        musicplayer.pressPlayButton();

        musicplayer.pressPauseButton(); // Or call pressPlayButton() again if it toggles
        assertFalse(musicplayer.isPlaying());
    }

    @Test
    public void testMusicPlayerIsOff_pressPlay_doesNotPlay() {
        Musicplayer musicplayer = new Musicplayer();
        musicplayer.pressPlayButton();
        assertFalse(musicplayer.isPlaying());
    }
}
