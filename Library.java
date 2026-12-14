
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Bryar Inman
 * @email binman@mtu.edu
 * @date 12/14/2026
 */

public class Library {

    private List<Book> books;

    // Default constructor
    public Library() {
        books = new ArrayList<Book>();
    }

    // Constructor that accepts a list of books
    public Library(List<Book> books) {
        this.books = new ArrayList<Book>(books);
    }

    // Loads books from a file
    public void loadBooks(String fileName) {

        try {
            Scanner input = new Scanner(new File(fileName));

            int numberOfBooks = Integer.parseInt(input.nextLine().trim());

            books.clear();

            for (int i = 0; i < numberOfBooks; i++) {

                int id = Integer.parseInt(input.nextLine().trim());

                String title = input.nextLine().trim();

                String author = input.nextLine().trim();

                String keywordLine = input.nextLine().trim();

                String[] keywordArray = keywordLine.split(",");

                List<String> keywords = new ArrayList<String>();

                for (String keyword : keywordArray) {
                    keywords.add(keyword.trim());
                }

                Book book = new Book(title, author, id, keywords);

                books.add(book);
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }

    // Returns a copy of all books
    public List<Book> getAllBooks() {
        return new ArrayList<Book>(books);
    }

    // Removes a book
    public void removeBook(Book book) {
        books.remove(book);
    }

    // Finds a book by ID
    public Book getBookById(int id) {

        for (Book book : books) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // Returns all unique keywords
    public List<String> getAllKeywords() {

        List<String> keywords = new ArrayList<String>();

        for (Book book : books) {
            keywords.addAll(book.getKeywords());
        }

        Set<String> uniqueKeywords = new LinkedHashSet<String>(keywords);

        return new ArrayList<String>(uniqueKeywords);
    }

    // Finds books by author
    public List<Book> getAllBooksByAuthor(String author) {

        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }

        return results;
    }

    // Finds books by keyword
    public List<Book> getAllBooksWithKeyword(String keyword) {

        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {

            for (String bookKeyword : book.getKeywords()) {

                if (bookKeyword.equalsIgnoreCase(keyword)) {
                    results.add(book);
                    break;
                }
            }
        }

        return results;
    }

    // Finds books with a matching title
    public List<Book> getAllBooksWithTitleLike(String search) {

        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {

            if (book.getTitle().toLowerCase().contains(search.toLowerCase())) {
                results.add(book);
            }
        }

        return results;
    }
}
