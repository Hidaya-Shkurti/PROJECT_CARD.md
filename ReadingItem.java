
package digitalreading;

public abstract class ReadingItem {

    private final String id;
    private final String title;
    private final String author;
    private final int minutesToRead;
    private boolean isRead;

    protected ReadingItem(String id, String title, String author,
                          int minutesToRead) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty.");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }

        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty.");
        }

        if (minutesToRead <= 0) {
            throw new IllegalArgumentException("Reading time must be greater than zero.");
        }

        this.id = id.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.minutesToRead = minutesToRead;
        this.isRead = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getMinutesToRead() {
        return minutesToRead;
    }

    public boolean isRead() {
        return isRead;
    }

    public void markAsRead() {
        this.isRead = true;
    }

    public String getSummary() {
        return "ID: " + id
                + " | Titulli: " + title
                + " | Autori: " + author
                + " | Koha: " + minutesToRead + " minuta"
                + " | Statusi: " + (isRead ? "Lexuar" : "Palexuar");
    }

    public abstract int calculatePoints();

    @Override
    public String toString() {
        return getSummary();
    }
}

       
  


