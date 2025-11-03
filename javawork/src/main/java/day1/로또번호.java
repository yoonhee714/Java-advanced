package day1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class 로또번호 {
	public static void main(String[] args) {
		// 리스트 변수 선언 ==> 중복값 제거하려면 set을 이용
		Set<Integer> list = new HashSet<>();
		int num = 0;

		// while(list.size()<6)
		while (list.size() < 6) {
			// 난수생성(1~20)
			num = (int) (Math.random() * 44 + 1);
			// 리스트에 추가 (add())
			list.add(num);
		}
		// 결과출력
		System.out.println(list);

	}
}
