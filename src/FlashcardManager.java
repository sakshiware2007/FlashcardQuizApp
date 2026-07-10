import java.util.ArrayList;

public class FlashcardManager {

    private ArrayList<Flashcard> flashcards = new ArrayList<>();

    public void addFlashcard(Flashcard card) {
        flashcards.add(card);
    }

    public void deleteFlashcard(int index) {
        if (index >= 0 && index < flashcards.size()) {
            flashcards.remove(index);
        }
    }

    public Flashcard getFlashcard(int index) {
        return flashcards.get(index);
    }

    public int size() {
        return flashcards.size();
    }
}
