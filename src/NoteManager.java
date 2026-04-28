import java.util.List;
import java.util.ArrayList;

class NoteManager {
    private List<MemorySnapshot> notes = new ArrayList<>();

    public void addNote(MemorySnapshot m) {
        notes.add(m);
    }

    public MemorySnapshot getNote(int index) {
        return notes.get(index);
    }
}
