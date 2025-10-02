package pl.gornik.book;

import java.util.UUID;

public class Book {
    private final UUID id;
    private String title;
    private String author;
    private int pages;
    private boolean isBorrowed;

    public Book(
            String title,
            String author,
            int pages) {
        this.id = UUID.randomUUID();
        this.title = normalizeTitle(title);
        this.author = author;
        this.pages = pages;
    }

    private static String normalizeTitle(String title) {
        return title.trim().toUpperCase();
    }

    public void borrow() {
        if (!isBorrowed) isBorrowed = true;
    }

    public void returnBook() {
        if (isBorrowed) isBorrowed = false;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", pages=" + pages +
                ", isBorrowed=" + isBorrowed +
                '}';
    }
}
