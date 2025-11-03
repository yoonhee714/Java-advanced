package day2;

public class CalcuratorTest {
	public static void main(String[] args) {
		
		Calcurator cal = new Calcurator(5,6);
		
		//원면적
		CircleArea cal2 = new CircleArea(5);
		
		cal.add();
		System.out.println(cal.result);
		
		cal.mul();
		System.out.println(cal.result);
		
		//원면적 테스트
		cal2.calArea();
		System.out.println(cal2.getArea());
		
		//정적메서드 호출(클래스 이름으로 접근, 객체 생성안함)
		double result = CircleArea.calArea(5);
		System.out.println(result);
	}
}
