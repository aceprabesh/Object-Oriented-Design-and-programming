package week1;

public class Qsn11 {

	private String title;
	private String author;
	private int year;

	public Qsn11() {
		// TODO Auto-generated constructor stub
	}

	public Qsn11(String title, String author, int year) {
		this.title = title;
		this.author = author;
		this.year = year;
	}

	@Override
	public String toString() {
		return "Book{title='" + title + "', author='" + author + "', year=" + year + "}";
	}

	public static void main(String[] args) {
		Qsn11 book = new Qsn11("Effective Java", "Joshua Bloch", 2018);
		System.out.println(book);
	}

}