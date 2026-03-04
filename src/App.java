import java.util.Scanner;

public class App {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            Menu();
        }

    }

    private static void Menu() {
        System.out.println("1.Kiem tra ten lop hoc :");
        System.out.println("2.Thoat");
        System.out.println("Nhap lua chon :");
        if(!scanner.hasNextInt()){
            System.out.println("vui long nhap so ");
            scanner.nextLine();
            return;

        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch(choice){
            case 1:
                ClassRoom classRoom = new ClassRoom();
                System.out.println("Nhap ten lop hoc :");
                String name = scanner.nextLine();
                System.out.println("Ten lop hoc " +(classRoom.valid(name) ? "hop le" : "khong hop le"));
                break;
            case 2:
                System.exit(0);
            default:
                System.out.println("Nhap ten lop hoc :");
                Menu();
        }
    }

}
