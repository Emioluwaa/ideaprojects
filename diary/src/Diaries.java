
import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private final List<Diary> diaries = new ArrayList<>();

    public void add(String username, String password) {

        Diary newDiary = new Diary(username, password);

        diaries.add(newDiary);
    }

    public Diary findByUsername(String username) {

        for (Diary diary : diaries) {

            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }

        throw new IllegalArgumentException("Diary not found for username: " + username);
    }

    public void delete(String username, String password) {

        Diary diary = findByUsername(username);

        diary.unlockDiary(password);

        if (diary.isLocked()) {
            throw new IllegalArgumentException("Incorrect password.");
        }

        diaries.remove(diary);
    }
}
