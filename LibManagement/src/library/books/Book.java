package library.books;

import library.members.Member;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean available = true;
    private Member borrowedBy;  // null if not borrowed

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public Member getBorrowedBy() { return borrowedBy; }

    public void borrow(Member member) {
        this.available = false;
        this.borrowedBy = member;
    }

    public void returnBook() {
        this.available = true;
        this.borrowedBy = null;
    }

    // Convert to CSV string
    public String toCSV() {
        return bookId + "," + title + "," + author + "," + available + "," +
                (borrowedBy == null ? "null" : borrowedBy.getMemberId());
    }

    // Create Book from CSV (borrower is linked later in LibraryManager)
    public static Book fromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) return null;
        int id = Integer.parseInt(parts[0]);
        String title = parts[1];
        String author = parts[2];
        boolean available = Boolean.parseBoolean(parts[3]);

        Book b = new Book(id, title, author);
        b.available = available;
        return b;
    }

    @Override
    public String toString() {
        return bookId + " - " + title + " by " + author +
                (available ? " [Available]" :
                        " [Borrowed by " + (borrowedBy != null ? borrowedBy.getName() : "Unknown") + "]");
    }

    // Used by LibraryManager to restore borrower
    public void setBorrowedBy(Member member) {
        this.borrowedBy = member;
    }
}
