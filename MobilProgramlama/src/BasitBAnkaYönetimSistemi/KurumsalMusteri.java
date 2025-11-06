package BasitBAnkaYönetimSistemi;

public class KurumsalMusteri implements Musteri {
	
	    private String isim;
	    private String adres;
	    private String telefon;
	    private String vergiNo;  // Kurumsal müşteriye özel

	    public KurumsalMusteri(String isim, String adres, String telefon, String vergiNo) {
	        this.isim = isim;
	        this.adres = adres;
	        this.telefon = telefon;
	        this.vergiNo = vergiNo;
	    }

	    @Override
	    public String getIsim() {
	        return isim;
	    }

	    @Override
	    public String getAdres() {
	        return adres;
	    }

	    @Override
	    public String getTelefon() {
	        return telefon;
	    }

	    public String getVergiNo() {
	        return vergiNo;
	    }

	    @Override
	    public String toString() {
	        return "KurumsalMusteri [isim=" + isim + ", adres=" + adres + ", telefon=" + telefon + ", vergiNo=" + vergiNo + "]";
	    
	}


}
