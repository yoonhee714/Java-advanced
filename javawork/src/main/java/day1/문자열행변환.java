package day1;

/*
 * 래퍼클래스
 * char      int      long   float   double <- 8가지
 * charater  Integer  Long   Float   Double 
 * 1. 객체화 -> null값 가능   파라미터 ?age=   --> Integer age
 * 2. 형번환
 * 3. 박싱/언박싱
 */
public class 문자열행변환 {
	public static void main(String[] args) {
		String strAge = "20";
		//string -> int
		int age = Integer.parseInt(strAge);
		
		System.out.println(strAge);
		System.out.println(age-1);
		
		//int -> String
		strAge = Integer.toString(age);
		
		System.out.println(Character.isDigit('a'));
		System.out.println(Character.isDigit('1'));
	}
}
