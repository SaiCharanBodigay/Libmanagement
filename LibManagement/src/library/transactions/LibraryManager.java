package library.transactions;

import library.books.Book;
import library.members.Member;

import java.io.*;
import java.util.HashMap;

public class LibraryManager {
    private HashMap<Integer, Book> catalog = new HashMap<>();
    private HashMap<Integer, Member> members = new HashMap<>();
    private static final String BOOK_FILE = "books.txt";
    private static final String MEMBER_FILE = "members.txt";

    public LibraryManager() {
        loadMembers();
        loadBooks();
    }

    // ---------------- Books ----------------
    public void addBook(Book book) {
        catalog.put(book.getBookId(), book);
        saveBooks();
    }

    public void borrowBook(int bookId, Member member) throws BookNotFoundException {
        Book book = getBook(bookId);
        if (book.isAvailable()) {
            book.borrow(member);
            saveBooks();
            System.out.println(member.getName() + " borrowed " + book.getTitle());
        } else {
            System.out.println("Sorry, " + book.getTitle() + " is already borrowed.");
        }
    }

    public void returnBook(int bookId, Member member) throws BookNotFoundException {
        Book book = getBook(bookId);
        if (!book.isAvailable() && book.getBorrowedBy().equals(member)) {
            book.returnBook();
            saveBooks();
            System.out.println(member.getName() + " returned " + book.getTitle());
        } else {
            System.out.println("This book was not borrowed by " + member.getName());
        }
    }

    public void showCatalog() {
        for (Book book : catalog.values()) {
            System.out.println(book);
        }
    }

    public Book getBook(int bookId) throws BookNotFoundException {
        if (!catalog.containsKey(bookId)) {
            throw new BookNotFoundException("Book with ID " + bookId + " not found!");
        }
        return catalog.get(bookId);
    }

    // ---------------- Members ----------------
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        saveMembers();
    }

    public Member getMember(int memberId) {
        return members.get(memberId);
    }

    public void showMembers() {
        for (Member m : members.values()) {
            System.out.println(m);
        }
    }

    // ---------------- File I/O ----------------
    private void saveBooks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOK_FILE))) {
            for (Book book : catalog.values()) {
                writer.write(book.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    private void loadBooks() {
        File file = new File(BOOK_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(BOOK_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Book b = Book.fromCSV(line);
                if (b != null) {
                    String[] parts = line.split(",");
                    String borrowerId = parts[4];
                    if (!"null".equals(borrowerId)) {
                        Member borrower = members.get(Integer.parseInt(borrowerId));
                        b.setBorrowedBy(borrower);
                    }
                    catalog.put(b.getBookId(), b);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }

    private void saveMembers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBER_FILE))) {
            for (Member member : members.values()) {
                writer.write(member.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    private void loadMembers() {
        File file = new File(MEMBER_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(MEMBER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Member m = Member.fromCSV(line);
                if (m != null) {
                    members.put(m.getMemberId(), m);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
    }
}

