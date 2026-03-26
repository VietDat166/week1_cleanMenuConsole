package main;

import java.util.Scanner;

public class day_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String ds = "Danh sách các món ăn là:\n";

		do {
			System.out.println("=======MENU=========");
			System.out.println("1. Thêm món ăn");
			System.out.println("2. Xem dánh sách");
			System.out.println("3. Thoát");
			System.out.println("Xin hãy đưa ra lựa chọn:");
			try {
				int chose = sc.nextInt();
				sc.nextLine();

				switch (chose) {
				case 1:
					System.out.println("Nhập món ăn bạn muốn thêm:");
					String mon = sc.nextLine();
					ds += mon + "\n";
					break;
				case 2:
					if (ds.isEmpty()) {
						System.out.println("Danh sách trống");
					} else {
						System.out.println(ds + "\n");
					}
					break;
				case 3:
					return;
				default:
					System.out.println("Lựa chọn không hợp lệ!");
				}
			} catch (Exception e) {
				System.out.println("Dữ liệu bạn nhập đã sai!");
				sc.nextLine();
			}
		} while (true);
	}
}
