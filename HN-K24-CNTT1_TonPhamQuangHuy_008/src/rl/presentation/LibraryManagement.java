package rl.presentation;
import java.util.Scanner;
import rl.business.LibraryBusiness;
public class LibraryManagement {
    public static void main(String[] args){
        int choice = 0;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("\n********************Library Management********************");
            System.out.println("1. Hien thi danh sach toan bo sach");
            System.out.println("2. Them moi sach");
            System.out.println("3. Cap nhat thong tin sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Tim sach");
            System.out.println("6. Thong ke tinh trang sach");
            System.out.println("7. Sap xep sach theo nam xuat ban giam dan");
            System.out.println("8. Thoat Chuong Trinh");
            System.out.print("Lua chon cua ban: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    LibraryBusiness.displayLibrary();
                    break;
                case 2:
                    LibraryBusiness.added(sc);
                    break;
                case 3:
                    LibraryBusiness.update(sc);
                    break;
                case 4:
                    LibraryBusiness.delete(sc);
                    break;
                case 5:
                    LibraryBusiness.search(sc);
                    break;
                case 6:
                    LibraryBusiness.statistic();
                    break;
                case 7:
                    LibraryBusiness.arrangeBook();
                    break;
                case 8:
                    break;
                default:
                    System.out.println("lua chon khong hop le!");
                    break;
            }
        }while(choice != 8);
    }
}
