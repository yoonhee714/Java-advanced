package day1;

import java.util.Random;
import java.util.Scanner;

public class 숫자맟추기 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int user;
		int com = (int)(Math.random() *100+1); //랜덤숫자생성
		int cnt = 0;
	
		// 반복문
		while (true) {
			// 메뉴출력
			System.out.println("게임시작");
			
			// 사용자 값을 입력
			user = scanner.nextInt();

			// 입력이 숫자가 아님 -> 오류메세지
			if (user < 0 && user > 100) {
				System.out.println("입력범위를 벗어났습니다.");
				continue;
			}
			// 사용자와 컴퓨터 선택출력
			if (user > com) {
				System.out.println("사용자:" + user + "Down");
				cnt++;
			}else if (user < com){
				System.out.println("사용자:" + user + "Up");
				cnt ++;
			}else if (user == com){
				System.out.println("사용자:" + user + "정답입니다!");
				cnt ++;
				break;
			}
			System.out.println("현재시도횟수:"+cnt);
		}
	}
}

