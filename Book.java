public class Book {
    private int id;
    private String title;
    private String author;
    private int isbn;
    private int pages;

    public Book() {
    }

    public Book(int id, String title, String author, int isbn, int pages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getIsbn() {
        return isbn;
    }

    public int getPages() {
        return pages;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void printBookInfo() {
        System.out.printf("| %-6d | %-25s | %-20s | %-15d | %-10d |\n",
                id, title, author, isbn, pages);
    }
}
