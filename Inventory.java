import java.util.ArrayList;
import java.util.Comparator;

public class Inventory {

    private ArrayList<Book> mainInventory = new ArrayList<>();
    private ArrayList<Book> lendingInventory = new ArrayList<>();

    public boolean idExists(int id) {
        for (Book b : mainInventory)
            if (b.getId() == id)
                return true;
        for (Book b : lendingInventory)
            if (b.getId() == id)
                return true;
        return false;
    }

    public void addBook(Book book) {
        mainInventory.add(book);
    }

    public boolean borrowBook(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                mainInventory.remove(b);
                lendingInventory.add(b);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(int id) {
        for (Book b : lendingInventory) {
            if (b.getId() == id) {
                lendingInventory.remove(b);
                mainInventory.add(b);
                return true;
            }
        }
        return false;
    }

    public void printTable(ArrayList<Book> list, String title) {
        System.out.println("\n" + title);
        System.out.println(
                "+--------+---------------------------+----------------------+-----------------+------------+");
        System.out.printf("| %-6s | %-25s | %-20s | %-15s | %-10s |\n",
                "ID", "Title", "Author", "ISBN", "Pages");
        System.out.println(
                "+--------+---------------------------+----------------------+-----------------+------------+");

        if (list.isEmpty()) {
            System.out.println(
                    "| No books found.                                                                      |");
        } else {
            list.sort(Comparator.comparingInt(Book::getId));
            for (Book b : list)
                b.printBookInfo();
        }

        System.out.println(
                "+--------+---------------------------+----------------------+-----------------+------------+");
        System.out.println("Total books: " + list.size());
    }

    public void printAll() {
        printTable(mainInventory, "AVAILABLE BOOKS");
        printTable(lendingInventory, "BORROWED BOOKS");
    }

    public void printBorrowedOnly() {
        printTable(lendingInventory, "BORROWED BOOKS ONLY");
    }

    public void searchByTitle(String title) {
        ArrayList<Book> matches = new ArrayList<>();
        String t = title.toLowerCase();

        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(t))
                matches.add(b);
        }

        printTable(matches, "SEARCH RESULTS");
    }
}
