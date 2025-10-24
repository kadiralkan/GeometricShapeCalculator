import java.util.Scanner;
public class Kare {
	private double kenar;
	public void hesapla(Scanner input) {
		System.out.println("Kenar uzunluğunu giriniz");
		kenar = input.nextDouble();
		double alan = kenar * kenar;
		double cevre = 4 * kenar;
		System.out.println("Karenin Alanı :" + alan);
		System.out.println("Karenin Çevresi :" + cevre);
		
	}


	

}
