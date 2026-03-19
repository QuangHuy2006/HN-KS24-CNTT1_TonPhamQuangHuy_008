package rl.business;

import rl.entity.Book;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class LibraryBusiness {
    static List<Book> library = new ArrayList<>();

    public static void displayLibrary(){
        System.out.printf("|%-7s|%-15s|%-15s|%-2s|%-20s|%-10s|", "Id", "Name", "Author", "Year", "Description", "Status");
        for(Book book: library){
            book.displayData();
        }
    }

    public static void added(Scanner sc){
        String regex = "^B[0-9]{3}";
        System.out.print("Nhap id muon them vao: ");
        String id = sc.nextLine();
        while(true){
            if(!id.matches(regex) || id.isBlank()) {
                System.out.println("Id khong dung dinh dang!");
                System.out.print("Nhap id sach (B***): ");
                id = sc.nextLine();
            }else break;
        }
        if(!library.isEmpty()){
        for (Book book : library) {
            if (book.getBookId().equals(id)) {
                System.out.print("Id trung lap!");
                System.out.print("Nhap id muon them vao: ");
                id = sc.nextLine();
            }
        }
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
        sc.nextLine();
        System.out.print("Nhap mo ta sach: ");
        String description = sc.nextLine();
        System.out.print("Nhap trang thai sach: ");
        boolean isAvailable = sc.nextBoolean();
        library.add(new Book(id, bookName,author,year,description,isAvailable));
    }

    public static void update(Scanner sc){
        System.out.print("Nhap id muon sua: ");
        String id = sc.nextLine();
        for (Book book : library) {
            if (book.getBookId().equals(id)) {
                System.out.print("Nhap tieu de sach: ");
                String bookName = sc.nextLine();
                while(true){
                    if(bookName.isBlank()){
                        bookName = book.getBookName();
                    }else
                        break;
                }
                System.out.print("Nhap ten tac gia: ");
                String author = sc.nextLine();
                while(true){
                    if(author.isBlank()){
                        author = book.getAuthor();
                    }else break;
                }
                System.out.print("Nhap nam xuat ban: ");
                int year = sc.nextInt();
                sc.nextLine();
                while(true){
                    if(year < 1900 || year > LocalDate.now().getYear()){
                        System.out.println("Nam xuat ban khong duoc lon hon nam hien tai va sau 1900!");
                        System.out.print("Nhap nam xuat ban: ");
                        year = sc.nextInt();
                    }else break;
                }
                System.out.print("Nhap mo ta sach: ");
                String description = sc.nextLine();
                if(description.isBlank()) description = book.getDescription();
                System.out.print("Nhap trang thai sach: ");
                boolean isAvailable = sc.nextBoolean();
                book.setBookId(id);
                book.setBookName(bookName);
                book.setAuthor(author);
                book.setYear(year);
                book.setDescription(description);
                book.setAvailable(isAvailable);
            }else{
                System.out.print("Id khong ton tai!");
            }
        }
    }

    public static void delete(Scanner sc){
        System.out.print("Nhap id muon them vao: ");
        String id = sc.nextLine();
        for (Book book : library) {
            if (book.getBookId().equals(id)) {
                library.remove(book);
                return;
            }
        }
        displayLibrary();
    }

    public static void search(Scanner sc){
        int count = 0;
        System.out.print("Nhap tieu de sach can tim kiem: ");
        String bookName = sc.nextLine();
        for (Book book : library) {
            if (book.getBookName().equalsIgnoreCase(bookName)) {
                book.displayData();
                count++;
            }
        }
        System.out.println("So luong sach tim thay: " + count);
    }

    public static void statistic(){
        int countRemainBook = 0;
        int countBorrowBook = 0;
        for (Book book : library) {
            if (book.isAvailable()) {
                countRemainBook++;
            }else{
                countBorrowBook++;
            }
        }
        System.out.println("So luong sach dang muon la: " + countBorrowBook);
        System.out.println("So luong sach ton kho la: " + countRemainBook);
    }

    public static void arrangeBook(){
        for(int i = 0 ; i < library.size(); i++){
            for(int j = 0; j < library.size() - i - 1; j++){
                if(library.get(j).getYear() < library.get(j + 1).getYear()){
                    Book temp = library.get(j);
                    library.set(j, library.get(j + 1));
                    library.set(j + 1, temp);
                }
            }
        }
        displayLibrary();
    }
}
