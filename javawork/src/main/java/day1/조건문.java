package day1;
/*
 * 근무시간 (9~18) 맞으면 Y/N
 */
public class 조건문 {
	public static void main(String[] args) {
		int workTime = 10;
		
		if ( 9 <= workTime && workTime <= 18) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		
		int sTime = 10;
		int eTime = 22;  //점심시간 1시간빼고
		
		//근무시간 계산
		int realTime = eTime - sTime - 1 ;
		//총근무시간이 8시간이상이면 "초과근무"출력
		if (realTime >= 8  ){
			System.out.println("초과근무");
		}
	}

}
