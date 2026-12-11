package digitalreading;

public abstract class ReadingItem {
private int id;
    private String title;
    private String author;
    private int minutesToRead;
    private boolean isRead;
    public ReadingItem(int id, String title, String author, int minutesToRead) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        if (minutesToRead <= 0) {
            throw new IllegalArgumentException("Reading time must be positive.");
        }

        this.id = id;
        this.title = title;
        this.author = author;
        this.minutesToRead = minutesToRead;
        this.isRead = false;
    }
    public int getId() {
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
public abstract int calculatePoints();

}
