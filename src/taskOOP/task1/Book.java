package taskOOP.task1;

public class Book {
    private String title;
    private String author;
    private int year;
    private boolean isAvailable = true;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void borrow() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " borrowed");
        } else {
            System.out.println(title + " is not available");
        }
    }

    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " returned");
    }

    public String getTitle() {
        return title;
    }
}

