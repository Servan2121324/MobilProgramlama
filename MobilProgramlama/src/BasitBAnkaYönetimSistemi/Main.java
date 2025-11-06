package BasitBAnkaYönetimSistemi;

public class Main {
  
	 public static void main(String[] args) {
		   Musteri bireysel = new BireyselMusteri("Ali Veli", "İstanbul", "05551234567");
	        Musteri kurumsal = new KurumsalMusteri("ABC Ltd.", "Ankara", "03121234567", "1234567890");

	        hesa hesap1 = new VadesizHesap(bireysel, 1000);
	        hesa hesap2 = new VadeliHesap(kurumsal, 5000);

	        hesap1.hesapBilgileri();
	        hesap1.paraYatir(500);
	        hesap1.paraCek(200);
	        System.out.println();

	        hesap2.hesapBilgileri();
	        hesap2.paraYatir(1000);
	        hesap2.paraCek(6000);  // Yetersiz bakiye kontrolü
	        hesap2.paraCek(4000);  // Başarılı çekim
	    }
	}
	











		 
	 