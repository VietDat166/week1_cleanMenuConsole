package main;

import java.util.ArrayList;
import java.util.Scanner;


public class day_01 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	ArrayList<String> ds = new ArrayList<>();
	
	 
	
	do {
		System.out.println("=======MENU=========");
		System.out.println("1. Thêm món ăn");
		System.out.println("2. Xem dánh sách");
		System.out.println("3. Thoát");
		System.out.println("Xin hãy đưa ra lựa chọn:");
		int chose = sc.nextInt();
		sc.nextLine();
		
		switch(chose) {
		case 1:
			System.out.println("Nhập món ăn bạn muốn thêm:");
			String mon = sc.nextLine();
			ds.add(mon);
			break;
		case 2:
			if(ds.isEmpty()) {
				System.out.println("Danh sách trống");
			}else {
				System.out.println("Danh sách món ăn hiện có là:"+ds);
			}
			break;
		case 3:
			return;
		default:
			System.out.println("Lựa chọn không hợp lệ!");
		}
	}while(true);
	
}
}
