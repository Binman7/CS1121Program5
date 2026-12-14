
public class LibraryTest {

    public static void main(String[] args) {

        Library library = new Library();

        library.loadBooks("librarybooks.txt");

        System.out.println("Total books: " + library.getAllBooks().size());

        Book firstBook = library.getAllBooks().get(0);

        System.out.println("First book: " + firstBook.getTitle());

        System.out.println("Find by ID: "
                + (library.getBookById(firstBook.getId()) != null));

        System.out.println("Unique keywords: "
                + library.getAllKeywords().size());

        System.out.println("Find by author: "
                + library.getAllBooksByAuthor(firstBook.getAuthor()).size());

        System.out.println("Find by keyword: "
                + library.getAllBooksWithKeyword(
                        firstBook.getKeywords().get(0)).size());

        System.out.println("Find by title: "
                + library.getAllBooksWithTitleLike(
                        firstBook.getTitle()).size());

        Library testLibrary = new Library(library.getAllBooks());

        testLibrary.removeBook(firstBook);

        System.out.println("Remove book test: "
                + (testLibrary.getAllBooks().size() == 211));

        System.out.println("Original library unchanged: "
                + (library.getAllBooks().size() == 212));
    }
}
