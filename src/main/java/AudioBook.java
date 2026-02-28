import java.time.LocalDateTime;

public class AudioBook extends Book {
    private String narrator;
    private int durationMinutes;
    
    public AudioBook(String title, String author, long ISBN, LocalDateTime publicationYear) {
        super(title, author, ISBN, publicationYear);
        this.narrator = "Unknown";
        this.durationMinutes = 0;
    }
    
    public String getNarrator() {
        return narrator;
    }
    
    public void setNarrator(String narrator) {
        this.narrator = narrator;
    }
    
    public int getDurationMinutes() {
        return durationMinutes;
    }
    
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    
    public String getBookType() {
        return "Audio Book";
    }
}
