package BasitBAnkaYönetimSistemi;

public class VadesizHesap extends  hesa {
   
	

	

	    public VadesizHesap(Musteri hesapSahibi, double bakiye) {
	        super(hesapSahibi, bakiye);
	    }

	    @Override
	    public void paraYatir(double miktar) {
	        setBakiye(getBakiye() + miktar);
	        System.out.println(miktar + " TL yatırıldı. Yeni bakiye: " + getBakiye());
	    }

	    @Override
	    public void paraCek(double miktar) {
	        if (getBakiye() >= miktar) {
	            setBakiye(getBakiye() - miktar);
	            System.out.println(miktar + " TL çekildi. Kalan bakiye: " + getBakiye());
	        } else {
	            System.out.println("Yetersiz bakiye!");
	        }
	    }

	    @Override
	    public void hesapBilgileri() {
	        System.out.println("Vadesiz Hesap Bilgileri:");
	        super.hesapBilgileri();
	    
	}

} 
