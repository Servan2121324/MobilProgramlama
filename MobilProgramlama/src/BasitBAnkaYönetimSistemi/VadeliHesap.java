package BasitBAnkaYönetimSistemi;



public class VadeliHesap extends hesa{
	
 

	    private double faizOrani = 0.02; // %2 çekim faizi örneği

	    public VadeliHesap(Musteri hesapSahibi, double bakiye) {
	        super(hesapSahibi, bakiye);
	    }

	    @Override
	    public void paraYatir(double miktar) {
	        setBakiye(getBakiye() + miktar);
	        System.out.println(miktar + " TL yatırıldı. Yeni bakiye: " + getBakiye());
	    }

	    @Override
	    public void paraCek(double miktar) {
	        double toplamCekim = miktar + (miktar * faizOrani);
	        if (getBakiye() >= toplamCekim) {
	            setBakiye(getBakiye() - toplamCekim);
	            System.out.println(miktar + " TL çekildi. Faiz kesintisi: " + (miktar * faizOrani) + " TL. Kalan bakiye: " + getBakiye());
	        } else {
	            System.out.println("Yetersiz bakiye (faiz dahil)!");
	        }
	    }

	    @Override
	    public void hesapBilgileri() {
	        System.out.println("Vadeli Hesap Bilgileri:");
	        super.hesapBilgileri();
	        System.out.println("Faiz Oranı: %" + (faizOrani * 100));
	    
	}



}
