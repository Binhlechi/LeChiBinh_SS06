package BT02;

import java.util.Scanner;

public class BT_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hoTen = "";
        String email = "";
        String soDienThoai = "";
        String matKhau = "";
        boolean isEntered = false;
        int choice;
        do {
            System.out.println("\n****************** QUẢN LÝ NGƯỜI DÙNG ******************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System. out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out. println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("\n--- Nhập thông tin người dùng ---");

                    System.out.print("Họ và tên: ");
                    hoTen = sc.nextLine();

                    System. out.print("Email: ");
                    email = sc.nextLine();

                    System.out.print("Số điện thoại: ");
                    soDienThoai = sc.nextLine();

                    System.out.print("Mật khẩu: ");
                    matKhau = sc.nextLine();

                    isEntered = true;
                    System. out.println("Đã nhập thông tin thành công!");
                    break;
                case 2:
                    if (!isEntered) {
                        System.out.println("Bạn chưa nhập thông tin!");
                        break;
                    }
                    String tenChuan = hoTen.trim();
                    tenChuan = tenChuan.replaceAll("\\s+", " ");
                    String[] words = tenChuan.split(" ");
                    tenChuan = "";
                    for (int i = 0; i < words.length; i++) {
                        if (words[i].length() > 0) {
                            // Viết hoa chữ cái đầu, viết thường các chữ còn lại
                            String word = words[i].substring(0, 1).toUpperCase() +
                                    words[i].substring(1).toLowerCase();
                            tenChuan += word;
                            if (i < words.length - 1) {
                                tenChuan += " ";
                            }
                        }
                    }
                    hoTen = tenChuan;
                    System.out.println("\nHọ tên sau khi chuẩn hóa: " + hoTen);
                    break;
                case 3:
                    if (!isEntered) {
                        System. out.println("Bạn chưa nhập thông tin!");
                        break;
                    }

                    boolean emailHopLe = true;
                    if (email.isEmpty()) {
                        emailHopLe = false;
                    }
                    else if (!email.contains("@") || email.indexOf("@") != email.lastIndexOf("@")) {
                        emailHopLe = false;
                    }
                    else {
                        int viTriAt = email.indexOf("@");
                        String truocAt = email.substring(0, viTriAt);
                        String sauAt = email.substring(viTriAt + 1);
                        if (truocAt.isEmpty() || sauAt.isEmpty()) {
                            emailHopLe = false;
                        }
                        else if (! sauAt.contains(".")) {
                            emailHopLe = false;
                        }
                        else if (sauAt.endsWith(".")) {
                            emailHopLe = false;
                        }
                    }
                    if (emailHopLe) {
                        System.out.println("\n Email hợp lệ:  " + email);
                    } else {
                        System.out.println("\n Email không hợp lệ!");
                    }
                    break;
                case 4:
                    if (!isEntered) {
                        System.out. println("Bạn chưa nhập thông tin!");
                        break;
                    }
                    boolean sdtHopLe = true;
                    if (soDienThoai.length() != 10) {
                        sdtHopLe = false;
                    }
                    else {
                        for (int i = 0; i < soDienThoai.length(); i++) {
                            char c = soDienThoai.charAt(i);
                            if (c < '0' || c > '9') {
                                sdtHopLe = false;
                                break;
                            }
                        }
                    }
                    if (sdtHopLe && ! soDienThoai.startsWith("0")) {
                        sdtHopLe = false;
                    }

                    if (sdtHopLe) {
                        System.out.println("\n✓ Số điện thoại hợp lệ: " + soDienThoai);
                    } else {
                        System.out.println("\n✗ Số điện thoại không hợp lệ!");
                        System.out.println("(Phải có 10 số, bắt đầu bằng 0)");
                    }
                    break;
                case 5:
                    if (!isEntered) {
                        System.out.println("Bạn chưa nhập thông tin!");
                        break;
                    }
                    boolean matKhauHopLe = true;
                    String lyDo = "";
                    if (matKhau. length() < 8) {
                        matKhauHopLe = false;
                        lyDo = "Mật khẩu phải có ít nhất 8 ký tự";
                    } else {
                        boolean coHoa = false;
                        boolean coThuong = false;
                        boolean coSo = false;
                        boolean coKyTuDacBiet = false;
                        for (int i = 0; i < matKhau.length(); i++) {
                            char c = matKhau.charAt(i);
                            if (c >= 'A' && c <= 'Z') {
                                coHoa = true;
                            }
                            else if (c >= 'a' && c <= 'z') {
                                coThuong = true;
                            }
                            else if (c >= '0' && c <= '9') {
                                coSo = true;
                            }
                            else {
                                coKyTuDacBiet = true;
                            }
                        }
                        if (! coHoa) {
                            matKhauHopLe = false;
                            lyDo = "Mật khẩu phải có ít nhất 1 chữ in hoa";
                        } else if (!coThuong) {
                            matKhauHopLe = false;
                            lyDo = "Mật khẩu phải có ít nhất 1 chữ thường";
                        } else if (!coSo) {
                            matKhauHopLe = false;
                            lyDo = "Mật khẩu phải có ít nhất 1 chữ số";
                        } else if (!coKyTuDacBiet) {
                            matKhauHopLe = false;
                            lyDo = "Mật khẩu phải có ít nhất 1 ký tự đặc biệt";
                        }
                    }
                    if (matKhauHopLe) {
                        System.out. println("\n✓ Mật khẩu hợp lệ!");
                    } else {
                        System.out.println("\n✗ Mật khẩu không hợp lệ!");
                        System.out.println("Lý do: " + lyDo);
                    }
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình.  Tạm biệt!");
                    break;
                default:
                    System.out. println("Lựa chọn không hợp lệ!  Vui lòng chọn lại.");
            }

        } while (choice != 6);
    }
}
