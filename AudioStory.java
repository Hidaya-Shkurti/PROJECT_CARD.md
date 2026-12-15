package digitalreading;

public class AudioStory extends ReadingItem {
    private final String narrator;

    public AudioStory(int id, String title, String author, int minutesToRead, String narrator) {
        super(id, title, author, minutesToRead);
        this.narrator = narrator;
    }

    public String getNarrator() {
        return narrator;
    }

    @Override
    public int calculatePoints() {
        return (getMinutesToRead() * 3) + 20;
    }

    @Override
    public String toString() {
        return super.toString() + " | Lloji: Tregim Audio (Tregimtari: " + narrator + ")";
    }
}
