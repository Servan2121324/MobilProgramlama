package BasitBAnkaYönetimSistemi;

public class BireyselMusteri implements Musteri {
  
	    private String isim;
	    private String adres;
	    private String telefon;

	    public BireyselMusteri(String isim, String adres, String telefon) {
	        this.isim = isim;
	        this.adres = adres;
	        this.telefon = telefon;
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

	    @Override
	    public String toString() {
	        return "BireyselMusteri [isim=" + isim + ", adres=" + adres + ", telefon=" + telefon + "]";
	    
	}

}
