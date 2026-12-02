package week1;

public class Qsn12 {

	private double width;
	private double height;

	public Qsn12() {
		// TODO Auto-generated constructor stub
	}

	public Qsn12(double width, double height) {
		this.width = width;
		this.height = height;
	}

	@Override
	public String toString() {
		return "Rectangle[width=" + width + ", height=" + height + "]";
	}

	public static void main(String[] args) {
		Qsn12 rectangle = new Qsn12(5.0, 3.5);
		System.out.println(rectangle);
	}

}