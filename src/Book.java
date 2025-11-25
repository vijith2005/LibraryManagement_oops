public class Book {
    private String bookname;
    private boolean bookavailable;
    private int bookId;

    public Book() {
        this.bookId = 0;
        this.bookname = "harrypotter";
        this.bookavailable = true;
    }

    public Book(int bookId, String bookname, boolean bookavailable) {
        this.bookId = bookId;
        this.bookname = bookname;
        this.bookavailable = bookavailable;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public boolean isBookavailable() {
        return bookavailable;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookavailable(boolean bookavailable) {
        this.bookavailable = bookavailable;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    @Override
    public String toString() {
        return "Book { bookId = " + bookId + ", name = " + bookname + ", available = " + bookavailable + " }";
    }
}
