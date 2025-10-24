import java.util.Scanner;
public class Cember {
	private double r;

	public void hesapla(Scanner input) {
	System.out.println("Yarıçapı Giriniz :");
	r = input.nextDouble();
	double alan = Math.PI * r * r;
	double cevre = 2 * Math.PI * r;
	System.out.println("Çemberin Alanı:" + alan);
	System.out.println("Çemberin Çevresi:" + cevre);
}


}