import java.util.Scanner;

public class Book {
    private int bookId;
    private String bookName;
    private String author;

    public Book() {
    }

    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã sách (int): ");
        this.bookId = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Nhập tên sách: ");
        this.bookName = scanner.nextLine().trim();

        System.out.print("Nhập tên tác giả: ");
        this.author = scanner.nextLine().trim();
    }

    public void displayData() {
        System.out.printf("| %-10d | %-25s | %-20s |\n", this.bookId, this.bookName, this.author);
    }
}