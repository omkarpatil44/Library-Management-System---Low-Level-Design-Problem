import java.time.LocalDateTime;

public class EBook extends Book {
    private String downloadLink;
    private double fileSizeMB;
    
    public EBook(String title, String author, long ISBN, LocalDateTime publicationYear) {
        super(title, author, ISBN, publicationYear);
        this.downloadLink = "Not available";
        this.fileSizeMB = 0.0;
    }
    
    public String getDownloadLink() {
        return downloadLink;
    }
    
    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }
    
    public double getFileSizeMB() {
        return fileSizeMB;
    }
    
    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }
    
    public String getBookType() {
        return "E-Book";
    }
}
