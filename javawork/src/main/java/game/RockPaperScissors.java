package game;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
	int user;
	int computer = 0;
	int win = 0;
	int lose = 0;
	int draw = 0;
	Random random = new Random();

	//승패판정로직
	void winLose() {
		if (user == computer) {
			System.out.println("무승부!");
			draw++;
		} else if (user == 1 && computer == 3 || user == 2 && computer == 1 || user == 3 && computer == 2) {
			System.out.println("사용자승리");
			win++;
		} else {
			System.out.println("사용자패배");
			lose++;
		}
	}
	
	// 현재 전적 출력
	void printReport() {
		System.out.println("현재 전적:" + win + "승 " + draw + "무 " + lose + "패");
	}

	//최종결과 출력
	void printResult() {
		System.out.println("현재 전적:" + win + "승 " + draw + "무 " + lose + "패");
	}
	

	public void start() {
		Scanner scanner = new Scanner(System.in);

		// 반복문
		while (true) {
			// 메뉴출력
			System.out.println("1가위 2바위 3보 0종료");

			// 사용자 값을 입력
			user = scanner.nextInt();

			// 0이면 종료
			if (user == 0)
				break;

			// 1~3이 아니면 다시 입력
			if (user > 3)
				continue;

			// 컴퓨터 선택생성
			computer = random.nextInt(3) + 1;
			// computer = (int)Math.random()*3+1;

			// 사용자와 컴퓨터 선택출력
			System.out.println("사용자:" + user + "컴퓨터:" + computer);

			// 승패판정로직
			winLose();
			
			// 현재 전적 출력
			printReport();
		}
		//최종 결과 출력
		printResult();
	}
}
