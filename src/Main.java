import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book[] listBooks = new Book[100];
        int currentIndex = 0;
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ THƯ VIỆN =====");
            System.out.println("1. Thêm mới sách");
            System.out.println("2. Sửa thông tin sách theo mã sách");
            System.out.println("3. Xóa sách theo mã sách");
            System.out.println("4. Hiển thị danh sách tất cả sách");
            System.out.println("5. Tìm kiếm sách theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1:
                    // 1. Thêm mới
                    if (currentIndex < listBooks.length) {
                        System.out.println("--- Nhập thông tin sách mới ---");
                        listBooks[currentIndex] = new Book();
                        listBooks[currentIndex].inputData(scanner);
                        currentIndex++;
                        System.out.println("Đã thêm sách thành công!");
                    } else {
                        System.out.println("Thư viện đã đầy (100 quyển), không thể thêm!");
                    }
                    break;

                case 2:
                    // 2. Sửa thông tin
                    System.out.print("Nhập mã sách cần sửa: ");
                    int updateId = Integer.parseInt(scanner.nextLine().trim());
                    int updateIndex = -1;

                    for (int i = 0; i < currentIndex; i++) {
                        if (listBooks[i].getBookId() == updateId) {
                            updateIndex = i;
                            break;
                        }
                    }

                    if (updateIndex != -1) {
                        System.out.println("Nhập thông tin mới cho sách:");
                        listBooks[updateIndex].inputData(scanner);
                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.err.println("Lỗi: Không tìm thấy sách với mã ID này!");
                    }
                    break;

                case 3:
                    // 3. Xóa sách
                    System.out.print("Nhập mã sách cần xóa: ");
                    int deleteId = Integer.parseInt(scanner.nextLine().trim());
                    int deleteIndex = -1;

                    for (int i = 0; i < currentIndex; i++) {
                        if (listBooks[i].getBookId() == deleteId) {
                            deleteIndex = i;
                            break;
                        }
                    }

                    if (deleteIndex != -1) {
                        for (int i = deleteIndex; i < currentIndex - 1; i++) {
                            listBooks[i] = listBooks[i + 1];
                        }
                        listBooks[currentIndex - 1] = null;
                        currentIndex--;
                        System.out.println("Đã xóa sách thành công!");
                    } else {
                        System.out.println("Không tìm thấy sách với mã ID này!");
                    }
                    break;

                case 4:
                    // 4. Hiển thị danh sách
                    if (currentIndex == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("--- DANH SÁCH SÁCH ---");
                        System.out.printf("| %-10s | %-25s | %-20s |\n", "Mã Sách", "Tên Sách", "Tác Giả");
                        System.out.println("----------------------------------------------------------------");
                        for (int i = 0; i < currentIndex; i++) {
                            listBooks[i].displayData();
                        }
                    }
                    break;

                case 5:
                    // 5. Tìm kiếm sách theo tên
                    System.out.print("Nhập tên sách cần tìm: ");
                    String searchKeyword = scanner.nextLine().trim().toLowerCase();
                    boolean isFound = false;

                    System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
                    System.out.printf("| %-10s | %-25s | %-20s |\n", "Mã Sách", "Tên Sách", "Tác Giả");
                    System.out.println("----------------------------------------------------------------");

                    for (int i = 0; i < currentIndex; i++) {
                        if (listBooks[i].getBookName().toLowerCase().contains(searchKeyword)) {
                            listBooks[i].displayData();
                            isFound = true;
                        }
                    }
                    if (!isFound) {
                        System.out.println("Không tìm thấy cuốn sách nào khớp với từ khóa!");
                    }
                    break;

                case 6:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.err.println("Lựa chọn không hợp lệ. Vui lòng nhập từ 1 đến 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}