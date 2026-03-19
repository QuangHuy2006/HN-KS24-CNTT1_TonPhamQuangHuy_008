package rl.entity;
import java.time.LocalDate;
import java.util.Scanner;
public class Book {
    private String bookId;
    private String bookName;
    private String author;
    private int year;
    private String description;
    private boolean isAvailable;

    public Book() {
    }

    public Book(String bookId, String bookName, String author, int year, String description, boolean isAvailable) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.year = year;
        this.description = description;
        this.isAvailable = isAvailable;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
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

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public static Book inputData(Scanner sc){
        String regex = "^B[0-9]{3}";
        System.out.print("Nhap id sach (B***): ");
        String bookId = sc.nextLine();
        while(true){
            if(!bookId.matches(regex)){
                System.out.println("Id khong dung dinh dang!");
                System.out.print("Nhap id sach (B***): ");
                bookId = sc.nextLine();
            }else break;
        }
        System.out.print("Nhap tieu de sach: ");
        String bookName = sc.nextLine();
        while(true){
            if(bookName.length() < 5){
                System.out.println("Tieu de sach phai nhieu hon 5 ki tu!");
                System.out.print("Nhap tieu de sach: ");
                bookName = sc.nextLine();
            }else break;
        }
        System.out.print("Nhap ten tac gia: ");
        String author = sc.nextLine();
        while(true){
            if(author.isBlank()){
                System.out.println("Ten tac gia khong duoc de trong!");
                System.out.print("Nhap ten tac gia: ");
                author = sc.nextLine();
            }else break;
        }
        System.out.print("Nhap nam xuat ban: ");
        int year = sc.nextInt();
        while(true){
            if(year < 1900 || year > LocalDate.now().getYear()){
                System.out.println("Nam xuat ban khong duoc lon hon nam hien tai va sau 1900!");
                System.out.print("Nhap nam xuat ban: ");
                year = sc.nextInt();
            }else break;
        }
        System.out.print("Nhap mo ta sacj: ");
        String description = sc.nextLine();
        System.out.print("Nhap trang thai sach: ");
        boolean isAvailable = sc.nextBoolean();
        return new Book(bookId,bookName,author,year,description,isAvailable);
    }

    public void displayData(){
        System.out.printf("\n|%-7s|%-15s|%-15s|%d|%-20s|%-10s|", bookId, bookName, author, year, description, isAvailable);
    }
}
