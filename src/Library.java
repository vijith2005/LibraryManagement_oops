import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;
    private List<User> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String bookname) {
        books.removeIf(b -> b.getBookname().equalsIgnoreCase(bookname));
    }

    public Book searchBook(String bookname) {
        for (Book b : books) {
            if (b.getBookname().equalsIgnoreCase(bookname)) {
                return b;
            }
        }
        return null;
    }
    public List<Book> showBooks() {
        return books;
    }
}
