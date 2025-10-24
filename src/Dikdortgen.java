import java.util.Scanner;
public class Dikdortgen {
	private double kisa;
	private double uzun;
	
	public void hesapla(Scanner input) {
		System.out.println("Kısa kenarı giriniz:");
	kisa = input.nextDouble();
	System.out.println("Kısa kenarı giriniz:");
	uzun = input.nextDouble();
	double alan = kisa * uzun;
	double cevre = 2 * (kisa + uzun);
	System.out.println("Dikdörtgenin Alanı:" + alan);
	System.out.println("Dikdörtgenin Çevresi" + cevre);
	
			
	}

	

	
}
