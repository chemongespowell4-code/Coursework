
package com.mycompany.coursework;




import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Library {
    private final List<Book> books;
    private final List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) { books.add(book); }
    public void registerMember(Member member) { members.add(member); }

    public boolean lendBook(Book book, Member member) {
        if (!book.isAvailable()) {
            System.out.println("Book already on loan: " + book.getTitle());
            return false;
        }
        Loan loan = new Loan(member, book, LocalDate.now(), LocalDate.now().plusWeeks(2));
        member.getLoans().add(loan);
        book.setAvailable(false);
        return true;
    }

    public boolean returnBook(Book book, Member member) {
        for (Loan loan : member.getLoans()) {
            if (loan.getBook().equals(book)) {
                member.getLoans().remove(loan);
                book.setAvailable(true);
                return true;
            }
        }
        System.out.println("No active loan found for book: " + book.getTitle());
        return false;
    }

    public Book searchBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }

    @Override
    public String toString() {
        return "Library[Books=" + books.size() + ", Members=" + members.size() + "]";
    }
}

