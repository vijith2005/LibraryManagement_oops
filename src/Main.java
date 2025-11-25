import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library lib = new Library();
        Scanner scan = new Scanner(System.in);
        boolean con = true;

        while (con) {
            System.out.println("1. Add book");
            System.out.println("2. Remove book");
            System.out.println("3. Search book");
            System.out.print("4.show all the books");
            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter book ID: ");
                    int id = scan.nextInt();
                    System.out.print("Enter book name: ");
                    String bname = scan.next();  // use nextLine() if names have spaces
                    Book book = new Book(id, bname, true);
                    lib.addBook(book);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter the book name to remove: ");
                    String dname = scan.next();
                    lib.removeBook(dname);
                    System.out.println("Book removed successfully!");
                    break;

                case 3:
                    System.out.print("Enter book name to search: ");
                    String sname = scan.next();
                    Book found = lib.searchBook(sname);
                    if (found != null) {
                        System.out.println("Book found: " + found);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 4:
                    System.out.println("The books are:");
                    for (Book b : lib.showBooks()) {
                        System.out.println(b);
                    }
                    break;
            }

            System.out.print("Want to continue the operation? Enter true or false: ");
            con = scan.next().equalsIgnoreCase("true");
        }
    }
}
