package day2;

public class CircleArea {
	// 반지름
	private double radius;
	private double area;

	
	// 원면적 계산 생성자
	public CircleArea(double radius) {
			this.radius = radius;
		}
	// getter,setter
	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	public double getArea() {
		return area;
	}

	// 원 면적 계산 메서드
	public static double calArea(int radius) {
		return Math.PI * radius * radius;
	}

	public void calArea() {
		area = Math.PI * radius * radius;
	}
}
