package digitalreading;

public abstract class ReadingItem {
	private final int id;
    private final String title;
    private final String author;
    private final int minutesToRead;
    private boolean isRead;
    
    protected ReadingItem(int id, String title, String author,int minutesToRead) {
	if (id <= 0) {
        throw new IllegalArgumentException("ID must be greater than zero.");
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

    this.id = id;
    this.title = title.trim();
    this.author = author.trim();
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
   
       
  


