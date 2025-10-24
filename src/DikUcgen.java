import java.util.Scanner;
public class DikUcgen {
	private double kenar;
	private double yukseklik;
	private double hipotenus;
	public void hesapla(Scanner input) {
		System.out.println("Dik üçgenin yüksekliğini giriniz :");
	    yukseklik = input.nextDouble();
		System.out.println("Dik üçgenin diğer kenarını giriniz :");
		kenar = input.nextDouble();
		hipotenus = Math.sqrt(kenar * kenar + yukseklik * yukseklik);
		double alan = kenar * yukseklik / 2;
		double cevre = kenar + yukseklik + hipotenus;
		System.out.println("Hipotenüs :" + hipotenus);
		System.out.println("Üçgenin alanı :" + alan);
		System.out.println("Üçgenin Çevresi :" + cevre);
		
		
	}

}
