package day1;

public class 배열과반복문2 {

	public static void main(String[] args) {
		//성적 5개
		int[] score = {5,4,3,5,2};
		
		//통과된 건수를 저장할 변수를 선언하고 0으로 초기화 
		int cnt = 0;
		
		//성적 출력
		for(int i = 0 ; i < score.length; i++) {
			//출력
			System.out.println(score[i]);
			
			//통과여부 3점이상이면 success / fail
			if(score[i] >=3 ) {
				//통과건수 ++
				cnt++;
				System.out.println("success");
			}else {
				System.out.println("fail");
			}
		}
		//통과된 건수 출력
		System.out.println("통과된건수:"+cnt);
	}
}
