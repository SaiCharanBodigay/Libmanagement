package library.transactions;

import library.books.Book;
import library.members.Member;

public class BorrowTask implements Runnable {
    private Book book;
    private Member member;

    public BorrowTask(Book book, Member member) {
        this.book = book;
        this.member = member;
    }

    @Override
    public void run() {
        synchronized (book) {
            if (book.isAvailable()) {
                book.borrow(member);   // ✅ call method, not field
                System.out.println(member.getName() + " borrowed " + book.getTitle());
            } else {
                System.out.println("Sorry, " + book.getTitle() + " is already borrowed by "
                        + book.getBorrowedBy().getName());
            }
        }
    }
}

