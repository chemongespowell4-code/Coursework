
package com.mycompany.coursework;


public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("111", "Java Basics", "Smith");
        Book b2 = new Book("222", "OOP Concepts", "Jones");
        Book b3 = new Book("333", "Data Structures", "Brown");

        Member m1 = new Member("M01", "Alice");
        Member m2 = new Member("M02", "Bob");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println("Initial Library: " + library);

        library.lendBook(b1, m1);
        library.lendBook(b2, m2);
        library.lendBook(b1, m2); // should fail

        System.out.println("After lending: " + library);

        library.returnBook(b1, m1);

        System.out.println("After returning: " + library);

        Book searchResult = library.searchBookByTitle("Data Structures");
        System.out.println("Search found: " + searchResult);
    }
}

