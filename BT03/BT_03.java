package BT03;

import java.util.Scanner;

public class BT_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] bienSoXe = new String[100];
        int count = 0;
        int choice;
        do {
            System.out.println("\n****************** QUẢN LÝ BIỂN SỐ XE ******************");
            System. out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System. out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("\nNhập số lượng biển số xe muốn thêm: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập biển số xe " + (i + 1) + " (VD: 30F-123.45): ");
                        String bienSo = sc.nextLine().trim();
                        boolean hopLe = kiemTraDinhDang(bienSo);

                        if (hopLe) {
                            bienSoXe[count] = bienSo;
                            count++;
                            System.out.println("✓ Đã thêm biển số:  " + bienSo);
                        } else {
                            System.out.println("✗ Biển số không hợp lệ!  Định dạng đúng: 30F-123.45");
                            i--;
                        }
                    }
                    System.out.println("Đã thêm xong " + n + " biển số!");
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("Chưa có biển số xe nào!");
                        break;
                    }

                    System.out.println("\n=== DANH SÁCH BIỂN SỐ XE ===");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". " + bienSoXe[i]);
                    }
                    System.out.println("Tổng số:  " + count + " biển số xe");
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("Chưa có biển số xe nào!");
                        break;
                    }

                    System.out.print("\nNhập biển số xe cần tìm: ");
                    String timKiem = sc.nextLine().trim();

                    boolean timThay = false;
                    System.out.println("\nKết quả tìm kiếm:");

                    for (int i = 0; i < count; i++) {
                        if (bienSoXe[i]. equalsIgnoreCase(timKiem)) {
                            System.out.println("✓ Tìm thấy:  " + bienSoXe[i] + " tại vị trí " + (i + 1));
                            timThay = true;
                        }
                    }
                    if (!timThay) {
                        System.out.println("✗ Không tìm thấy biển số xe:  " + timKiem);
                    }
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("Chưa có biển số xe nào!");
                        break;
                    }

                    System.out.println("\nMột số mã tỉnh:");
                    System.out.println("29, 30 - Hà Nội");
                    System.out.println("51, 52 - TP. HCM");
                    System. out.println("16 - Thái Bình");
                    System.out.println("43 - Đà Nẵng");
                    System.out.print("\nNhập mã tỉnh cần tìm: ");
                    String maTinh = sc.nextLine().trim();
                    System.out.println("\nCác biển số xe có mã tỉnh " + maTinh + ":");
                    int dem = 0;
                    for (int i = 0; i < count; i++) {
                        String ma = layMaTinh(bienSoXe[i]);

                        if (ma.equals(maTinh)) {
                            System.out.println("  " + bienSoXe[i]);
                            dem++;
                        }
                    }
                    if (dem == 0) {
                        System.out.println("Không tìm thấy biển số nào!");
                    } else {
                        System.out.println("Tổng:  " + dem + " biển số xe");
                    }
                    break;
                case 5:
                    if (count == 0) {
                        System.out. println("Chưa có biển số xe nào!");
                        break;
                    }
                    for (int i = 0; i < count - 1; i++) {
                        for (int j = 0; j < count - i - 1; j++) {
                            if (bienSoXe[j].compareTo(bienSoXe[j + 1]) > 0) {
                                String temp = bienSoXe[j];
                                bienSoXe[j] = bienSoXe[j + 1];
                                bienSoXe[j + 1] = temp;
                            }
                        }
                    }

                    System.out.println("\n Đã sắp xếp biển số xe tăng dần!");
                    System.out. println("\n=== DANH SÁCH SAU KHI SẮP XẾP ===");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". " + bienSoXe[i]);
                    }
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình.  Tạm biệt!");
                    break;

                default:
                    System.out. println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        } while (choice != 6);

        sc.close();
    }
    static boolean kiemTraDinhDang(String bienSo) {
        if (bienSo == null || bienSo.isEmpty()) {
            return false;
        }

        String regex = "^[0-9]{2}[A-Z][0-9]-[0-9]{3}\\.[0-9]{2}$";
        return bienSo.matches(regex);
    }
    static String layMaTinh(String bienSo) {
        String maTinh = "";
        for (char c : bienSo.toCharArray()) {
            if (c >= '0' && c <= '9') {
                maTinh += c;
            } else {
                break;
            }
        }
        return maTinh;
    }
}
