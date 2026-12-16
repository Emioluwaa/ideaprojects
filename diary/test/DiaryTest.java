import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DiaryTest {

    private Diary diary;

    @Before
    public void setUp() {
        diary = new Diary("Samuel", "1234");
    }

    @Test
    public void testThatDiaryIsLockedByDefault() {
        assertTrue(diary.isLocked());
    }

    @Test
    public void testUnlockDiaryWithCorrectPassword() {
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());
    }

    @Test
    public void testUnlockDiaryWithWrongPasswordRemainsLocked() {
        diary.unlockDiary("0000");
        assertTrue(diary.isLocked());
    }

    @Test
    public void testLockDiary() {
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());

        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    public void testCreateAndFindEntryById() {
        diary.unlockDiary("1234");
        diary.createEntry("My First Day", "Today was a good day");

        Entry entry = diary.findEntryById(1);
        assertNotNull(entry);
        assertEquals(1, entry.getId());
        assertEquals("My First Day", entry.getTitle());
        assertEquals("Today was a good day", entry.getBody());
        assertNotNull(entry.getDateCreated());
    }

    @Test
    public void testUpdateEntry() {
        diary.unlockDiary("1234");
        diary.createEntry("Old Title", "Old Body");

        diary.updateEntry(1, "New Title", "New Body");

        Entry entry = diary.findEntryById(1);
        assertEquals("New Title", entry.getTitle());
        assertEquals("New Body", entry.getBody());
    }

    @Test
    public void testDeleteEntry() {
        diary.unlockDiary("1234");
        diary.createEntry("My First Day", "Today was a good day");

        diary.deleteEntry(1);

        assertNull(diary.findEntryById(1));
    }

    @Test(expected = IllegalStateException.class)
    public void testCannotCreateEntryWhenLocked() {
        diary.createEntry("Secret", "Should fail");
    }

    @Test(expected = IllegalStateException.class)
    public void testCannotFindEntryWhenLocked() {
        diary.unlockDiary("1234");
        diary.createEntry("Secret", "Saved");
        diary.lockDiary();

        diary.findEntryById(1);
    }

    @Test(expected = IllegalStateException.class)
    public void testCannotUpdateEntryWhenLocked() {
        diary.unlockDiary("1234");
        diary.createEntry("Secret", "Saved");
        diary.lockDiary();

        diary.updateEntry(1, "New", "Body");
    }

    @Test(expected = IllegalStateException.class)
    public void testCannotDeleteEntryWhenLocked() {
        diary.unlockDiary("1234");
        diary.createEntry("Secret", "Saved");
        diary.lockDiary();

        diary.deleteEntry(1);
    }
}
