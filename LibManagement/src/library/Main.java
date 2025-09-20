package library;

import library.books.Book;
import library.members.Member;
import library.transactions.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n===== 📚 Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Show Catalog");
            System.out.println("3. Add Member");
            System.out.println("4. Show Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int bookId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        manager.addBook(new Book(bookId, title, author));
                        System.out.println("Book added successfully!");
                        break;

                    case 2:
                        manager.showCatalog();
                        break;

                    case 3:
                        System.out.print("Enter Member ID: ");
                        int memberId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Type (Student/Faculty): ");
                        String type = sc.nextLine();
                        manager.addMember(new Member(memberId, name, type));
                        System.out.println("Member added successfully!");
                        break;

                    case 4:
                        manager.showMembers();
                        break;

                    case 5:
                        System.out.print("Enter Member ID: ");
                        int borrowerId = sc.nextInt();
                        Member borrower = manager.getMember(borrowerId);
                        if (borrower == null) {
                            System.out.println("No such member!");
                            break;
                        }
                        System.out.print("Enter Book ID: ");
                        int borrowBookId = sc.nextInt();
                        manager.borrowBook(borrowBookId, borrower);
                        break;

                    case 6:
                        System.out.print("Enter Member ID: ");
                        int returnerId = sc.nextInt();
                        Member returner = manager.getMember(returnerId);
                        if (returner == null) {
                            System.out.println("No such member!");
                            break;
                        }
                        System.out.print("Enter Book ID: ");
                        int returnBookId = sc.nextInt();
                        manager.returnBook(returnBookId, returner);
                        break;

                    case 7:
                        System.out.println("Exiting Library System. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice, try again.");
                }
            } catch (BookNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 7);

        sc.close();
    }
}