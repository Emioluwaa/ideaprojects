import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DiariesTest {

    private Diaries diaries;

    @Before
    public void setUp() {
        diaries = new Diaries();
    }

    @Test
    public void testAddAndFindDiaryByUsername() {
        diaries.add("Samuel", "1234");

        Diary foundDiary = diaries.findByUsername("Samuel");
        assertNotNull(foundDiary);
        assertEquals("Samuel", foundDiary.getUsername());
    }

    @Test
    public void testFindNonExistentUsernameThrowsException() {
        diaries.add("Samuel", "1234");

        assertThrows(IllegalArgumentException.class, () -> {
            diaries.findByUsername("UnknownUser");
        });
    }

    @Test
    public void testDeleteDiaryWithCorrectPassword() {
        diaries.add("Samuel", "1234");
        diaries.delete("Samuel", "1234");

        assertThrows(IllegalArgumentException.class, () -> {
            diaries.findByUsername("Samuel");
        });
    }

    @Test
    public void testDeleteDiaryWithWrongPasswordThrowsException() {
        diaries.add("Samuel", "1234");

        assertThrows(IllegalArgumentException.class, () -> {
            diaries.delete("Samuel", "0000");
        });
    }

    @Test
    public void testDeleteNonExistentDiaryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.delete("GhostUser", "1234");
        });
    }
}
