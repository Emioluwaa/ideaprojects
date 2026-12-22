
import java.util.ArrayList;
import java.util.List;

public class Diary {

    private final String username;
    private final String password;
    private boolean isLocked = true;
    private final List<Entry> entries = new ArrayList<>();

    public Diary(String username, String password) {

        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }

        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {

        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Incorrect password.");
        }

        isLocked = false;
    }

    public void lockDiary() {
        isLocked = true;
    }

    public void createEntry(String title, String body) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked. Unlock it first.");
        }

        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (body == null || body.isEmpty()) {
            throw new IllegalArgumentException("Entry body cannot be empty.");
        }

        int id = entries.size() + 1;

        Entry newEntry = new Entry(id, title, body);

        entries.add(newEntry);
    }

    public Entry findEntryById(int id) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }

        for (Entry entry : entries) {

            if (entry.getId() == id) {
                return entry;
            }
        }

        throw new IllegalArgumentException("Entry not found.");
    }

    public void updateEntry(int id, String title, String body) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }

        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (body == null || body.isEmpty()) {
            throw new IllegalArgumentException("Entry body cannot be empty.");
        }

        Entry entry = findEntryById(id);

        entry.setTitle(title);
        entry.setBody(body);
    }

    public void deleteEntry(int id) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }

        Entry entry = findEntryById(id);

        entries.remove(entry);
    }
}
