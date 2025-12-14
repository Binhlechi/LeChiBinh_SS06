package BT01;

import java.util.Scanner;

public class BT_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng sinh viên: ");
        int n = sc.nextInt();
        float scores[] = new float[n];
        boolean isEntered = false;
        int choice;
        do{
            System.out.println("\n******************QUẢN LÝ ĐIỂM SV******************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out. println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("\nNhập điểm cho" + n + "sinh viên: ");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Điểm sinh viên" + (i + 1) + ": ");
                        scores[i] = sc.nextFloat();
                    }
                    isEntered = true;
                    System.out.println();
                    break;
                case 2:
                    if(!isEntered) {
                        System.out.println("Bạn chưa nhập điểm: ");
                        break;
                    }
                    System.out.println("\nDanh sách điểm sinh viên:");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên " + (i + 1) + ": " + scores[i]);
                    }
                    break;
                case 3:
                    if(!isEntered) {
                        System.out.println("Bạn chưa nhập điểm: ");
                        break;
                    }
                    float sum = 0;
                    for(float score : scores) {
                        sum += score;
                    }
                    float avg =  sum / n;
                    System.out.println("\nĐiểm trung bình của sinh viên" +avg);
                case 4:
                    if(!isEntered) {
                        System.out.println("Bạn chưa nhập điểm: ");
                        break;
                    }
                    float min = scores[0];
                    float max = scores[0];
                    for(float score : scores) {
                        if(score < min) min = score;
                        if(score > max) max = score;
                    }
                    System.out.println("\nĐiểm cao nhất: " + max);
                    System.out.println("Điểm thấp nhất: " +min);
                case 5:
                    if(!isEntered) {
                        System.out.println("Bạn chưa nhập điểm: ");
                        break;
                    }
                    int pass = 0;
                    int fail = 0;
                    for(float score : scores) {
                        if(score < 5) pass++;
                        else fail++;
                    }
                    System.out.println("Số sinh viên đạt: " + pass);
                    System.out.println("Số sinh viên trượt: " + fail);
                case  6:
                    if(!isEntered) {
                        System.out.println("Bạn chưa nhập điểm: ");
                        break;
                    }
                    for (int i = 0; i < n - 1; i++) {
                        for (int j = 0; j < n - i - 1; j++) {
                            if (scores[j] > scores[j + 1]) {
                                float temp = scores[j];
                                scores[j] = scores[j + 1];
                                scores[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("\nĐã sắp xếp điểm tăng dần!");
                    System.out.println("Danh sách điểm sau khi sắp xếp:");
                    for (float score : scores) {
                        System.out.print(score + " ");
                    }
                    System.out.println();
                    break;
                case 7:
                    if(!isEntered) {
                        System.out.println("Bạn chưa nhập điểm: ");
                        break;
                    }
                    int excellent = 0;
                    int good = 0;
                    for (float score : scores) {
                        if (score >= 8) {
                            excellent++;
                        } else if (score >= 6.5) {
                            good++;
                        }
                    }
                    System.out.println("Số sinh viên xuất sắc: " + excellent);
                    System.out.println("Số sinh viên giỏi: " + good);
                    break;
                case 8:
                    System.out.println("Thoát");
                    break;
                    default:
                        System.err.println("Chọn lại nhé");
            }
        } while (choice != 8);
    }
}
