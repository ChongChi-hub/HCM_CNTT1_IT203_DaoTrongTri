import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Mảng lưu trữ tối đa 100 MSSV
        String[] mssvList = new String[100];
        // Biến theo dõi số lượng phần tử hiện tại trong mảng
        int currentSize = 0;
        int choice = 0;

        // Biểu thức chính quy (Regex): Bắt đầu bằng 'B', theo sau là đúng 7 chữ số
        String regexPattern = "B\\d{7}$";

        do {
            // Hiển thị Menu
            System.out.println("\n---------- CHƯƠNG TRÌNH QUẢN LÝ MSSV ----------");
            System.out.println("1. Hiển thị danh sách MSSV.");
            System.out.println("2. Thêm mới MSSV.");
            System.out.println("3. Cập nhật MSSV theo vị trí (index).");
            System.out.println("4. Xóa MSSV.");
            System.out.println("5. Tìm kiếm MSSV.");
            System.out.println("6. Thoát.");
            System.out.print("Vui lòng chọn chức năng (1-6): ");

            // Xử lý nếu người dùng nhập chữ thay vì số
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xử lý trôi lệnh
            } else {
                System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập số!");
                scanner.nextLine(); // Xử lý trôi lệnh
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n---------- DANH SÁCH MSSV HIỆN CÓ ----------");
                    if (currentSize == 0) {
                        System.out.println("Danh sách hiện đang rỗng.");
                    } else {
                        for (int i = 0; i < currentSize; i++) {
                            System.out.printf("STT %d: %s\n", (i + 1), mssvList[i]);
                        }
                    }
                    break;

                case 2:
                    if (currentSize >= 100) {
                        System.out.println("Mảng đã đầy (100 phần tử), không thể thêm mới!");
                        break;
                    }

                    String newMssv;
                    while (true) {
                        System.out.print("Nhập MSSV mới (Định dạng Bxxxxxxx, VD: B1234567): ");
                        newMssv = scanner.nextLine();

                        // Kiểm tra Validate với Regex
                        if (newMssv.matches(regexPattern)) {
                            break; // Thoát vòng lặp nếu định dạng đúng
                        } else {
                            System.out.println("Định dạng sai! MSSV phải bắt đầu bằng 'B' và theo sau là đúng 7 chữ số.");
                        }
                    }

                    mssvList[currentSize] = newMssv;
                    currentSize++;
                    System.out.println("Thêm mới thành công!");
                    break;

                case 3:
                    if (currentSize == 0) {
                        System.out.println("Danh sách rỗng, không có gì để cập nhật.");
                        break;
                    }

                    System.out.print("Nhập vị trí (index) cần sửa (0 đến " + (currentSize - 1) + "): ");
                    int updateIndex = scanner.nextInt();
                    scanner.nextLine(); // Xử lý trôi lệnh

                    // Kiểm tra tính hợp lệ của index
                    if (updateIndex >= 0 && updateIndex < currentSize) {
                        String updatedMssv;
                        while (true) {
                            System.out.print("Nhập MSSV mới để thay thế (Định dạng Bxxxxxxx): ");
                            updatedMssv = scanner.nextLine();

                            if (updatedMssv.matches(regexPattern)) {
                                break;
                            } else {
                                System.out.println("Định dạng sai! MSSV phải bắt đầu bằng 'B' và theo sau là đúng 7 chữ số.");
                            }
                        }
                        mssvList[updateIndex] = updatedMssv;
                        System.out.println("Cập nhật MSSV thành công!");
                    } else {
                        System.out.println("Index không hợp lệ!");
                    }
                    break;

                case 4:
                    if (currentSize == 0) {
                        System.out.println("Danh sách rỗng, không có gì để xóa.");
                        break;
                    }

                    System.out.print("Nhập MSSV cần xóa: ");
                    String mssvToDelete = scanner.nextLine();

                    int deleteIndex = -1;
                    // Tìm vị trí của MSSV cần xóa
                    for (int i = 0; i < currentSize; i++) {
                        if (mssvList[i].equals(mssvToDelete)) {
                            deleteIndex = i;
                            break;
                        }
                    }

                    if (deleteIndex != -1) {
                        // Tìm thấy, tiến hành dồn mảng lên để lấp chỗ trống
                        for (int i = deleteIndex; i < currentSize - 1; i++) {
                            mssvList[i] = mssvList[i + 1];
                        }
                        // Gán phần tử cuối cùng thành null và giảm kích thước mảng
                        mssvList[currentSize - 1] = null;
                        currentSize--;
                        System.out.println("Đã xóa MSSV và dồn mảng thành công!");
                    } else {
                        System.out.println("Không tìm thấy MSSV này trong danh sách!");
                    }
                    break;

                case 5:
                    if (currentSize == 0) {
                        System.out.println("Danh sách rỗng.");
                        break;
                    }

                    System.out.print("Nhập chuỗi ký tự cần tìm kiếm: ");
                    String searchKeyword = scanner.nextLine();
                    boolean found = false;

                    System.out.println("---------- KẾT QUẢ TÌM KIẾM ----------");
                    for (int i = 0; i < currentSize; i++) {
                        if (mssvList[i].toLowerCase().contains(searchKeyword.toLowerCase())) {
                            System.out.printf("STT %d: %s\n", (i + 1), mssvList[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy MSSV nào chứa chuỗi '" + searchKeyword + "'.");
                    }
                    break;

                case 6:
                    System.out.println("Đang thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không có trong menu. Vui lòng nhập từ 1 đến 6.");
                    break;
            }
        } while (choice != 6);

        scanner.close();
    }
}