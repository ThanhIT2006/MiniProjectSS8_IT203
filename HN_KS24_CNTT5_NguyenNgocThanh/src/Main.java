import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] students;
    static int n= 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("""
                    ======== QUẢN LÝ ĐIỂM SINH VIÊN ========
                    1. Nhập danh sách sinh viên
                    2. Hiển thị danh sách sinh viên
                    3. Tìm kiếm sinh viên theo học lực
                    4. Sắp xếp theo học lực giảm dần
                    5. Thoát
                    ========================================
                    """);
            System.out.println("Nhập lựa chọn của bạn:");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByRank();
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 5);
    }
    static void inputStudents() {
        System.out.print("Nhap so luong sinh vien: ");
        n = Integer.parseInt(sc.nextLine());
        students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap sinh vien thu " + (i + 1));

            String id;
            do {
                System.out.print("Ma SV: ");
                id = sc.nextLine();
            } while (!id.matches("SV\\d{3}"));

            System.out.print("Ho ten: ");
            String name = sc.nextLine();

            System.out.print("Diem trung binh: ");
            double score = Double.parseDouble(sc.nextLine());

            students[i] = new Student(id, name, score);
        }
    }



    static void displayStudents() {
        for (int i = 0; i < n; i++) {
            System.out.println(students[i].toString());
        }
    }

    static void searchByRank() {
        System.out.print("Nhap hoc luc can tim (Gioi/Kha/Trung Binh): ");
        String rank = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (students[i].getRank().equals(rank)) {
                System.out.println(students[i].toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay sinh vien nao!");
        }
    }

    static void sortByRank(){
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = i+1; j < students.length; j++) {
                if (students[i].getScore() < students[j].getScore()){
                    Student temp = students[i];
                    students[i]= students[j];
                    students[j]= temp;
                }
            }
        }
        System.out.println("Đã sắp xếp thành công");
    }
}