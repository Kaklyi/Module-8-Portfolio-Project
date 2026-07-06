import java.util.Scanner;

public class Main {

    public static int getNumberInput(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt())
                return sc.nextInt();
            System.out.println("Please enter a number.");
            sc.nextLine();
        }
    }

    public static String getTextInput(Scanner sc, String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();
            if (!input.isEmpty())
                return input;
            System.out.println("Input cannot be empty.");
        }
    }

    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====================== Library Menu ======================");
            System.out.println("   1. Add Book");
            System.out.println("   2. Borrow Book");
            System.out.println("   3. Return Book");
            System.out.println("   4. Search by Title");
            System.out.println("   5. Print All Books");
            System.out.println("   6. Print Borrowed Only");
            System.out.println("   7. Exit");
            System.out.println("==========================================================");
            System.out.print("Select an option: ");

            choice = getNumberInput(sc, "");

            switch (choice) {

                case 1:
                    int id;
                    while (true) {
                        id = getNumberInput(sc, "ID: ");
                        if (!inventory.idExists(id))
                            break;
                        System.out.println("ID already exists. Enter a different ID.");
                    }

                    sc.nextLine();
                    String title = getTextInput(sc, "Title: ");
                    String author = getTextInput(sc, "Author: ");
                    int isbn = getNumberInput(sc, "ISBN (numbers only): ");
                    int pages = getNumberInput(sc, "Pages (numbers only): ");

                    inventory.addBook(new Book(id, title, author, isbn, pages));
                    System.out.println("Book added.");
                    break;

                case 2:
                    int borrowId = getNumberInput(sc, "Enter ID to borrow: ");
                    System.out.println(inventory.borrowBook(borrowId)
                            ? "Book successfully borrowed."
                            : "Book not found or unavailable.");
                    break;

                case 3:
                    int returnId = getNumberInput(sc, "Enter ID to return: ");
                    System.out.println(inventory.returnBook(returnId)
                            ? "Book successfully returned."
                            : "Book not found in lending inventory.");
                    break;

                case 4:
                    sc.nextLine();
                    String search = getTextInput(sc, "Enter title: ");
                    inventory.searchByTitle(search);
                    break;

                case 5:
                    inventory.printAll();
                    break;

                case 6:
                    inventory.printBorrowedOnly();
                    break;

                case 7:
                    System.out.println("Exiting program. Goodbye.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 7);

        sc.close();
    }
}
