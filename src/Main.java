import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
System.out.println("===Alan-Çevre Hesaplayıcı===");
System.out.println("1 - Çember");
System.out.println("2 - Dikdörtgen");
System.out.println("3 - Kare");
System.out.println("4 - Dik Üçgen");
System.out.println("Bir seçenek girin: ");
int secim = input.nextInt();
switch(secim) {
case 1:
	Cember cember = new Cember();
	cember.hesapla(input);
	break;
case 2:
	Dikdortgen dikdortgen = new Dikdortgen ();
	dikdortgen.hesapla(input);
	break;
case 3:
	Kare kare = new Kare ();
	kare.hesapla(input);
	break;
case 4:
	DikUcgen dikucgen = new DikUcgen();
	dikucgen.hesapla(input);
	break;
	default:
		System.out.println("Geçersiz Seçim!");
	
}
input.close();


	}

}
