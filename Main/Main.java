package Main;

import Models.Author;
import Models.Library;

import java.awt.print.Book;

public class Main {
    public static void main(String[] args) {

        Author author = new Author("Stephen King", 75);
        Book book = new Book();
        Library library = new Library("Central Library", "Main Street 10");

        System.out.println(author.toString());
        System.out.println(book.toString());
        System.out.println(library.toString());
    }
}