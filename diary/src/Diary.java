import java.util.ArrayList;
import java.util.List;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked = true;
    private List<Entry> entries = new ArrayList<>();

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            this.isLocked = false;
        }
    }

    public void lockDiary() {
        this.isLocked = true;
    }

    public void createEntry(String title, String body) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked. Unlock it first.");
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
        return null;
    }
    public void updateEntry(int id, String title, String body) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }
        Entry entry = findEntryById(id);
        if (entry != null) {
            entry.setTitle(title);
            entry.setBody(body);
        }
    }

    public void deleteEntry(int id) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }
        Entry entry = findEntryById(id);
        if (entry != null) {
            entries.remove(entry);
        }
    }

}
