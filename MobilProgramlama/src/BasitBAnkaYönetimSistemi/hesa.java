package BasitBAnkaYönetimSistemi;

public abstract  class hesa implements Hesaplaİslemleri {
	 private static int sayac = 1000; // Otomatik hesap no için sayaç

	 
	 
	 
	    private int hesapNo;
	    private Musteri hesapSahibi;
	    private double bakiye;

	    public hesa(Musteri hesapSahibi, double bakiye) {
	        this.hesapNo = ++sayac;  // Her hesap açıldığında numara artar
	        this.hesapSahibi = hesapSahibi;
	        this.bakiye = bakiye;
	    }

	    public int getHesapNo() {
	        return hesapNo;
	    }

	    public Musteri getHesapSahibi() {
	        return hesapSahibi;
	    }

	    public double getBakiye() {
	        return bakiye;
	    }

	    protected void setBakiye(double bakiye) {
	        this.bakiye = bakiye;
	    }

	    @Override
	    public void hesapBilgileri() {
	        System.out.println("Hesap No: " + hesapNo);
	        System.out.println("Hesap Sahibi: " + hesapSahibi.getIsim());
	        System.out.println("Bakiye: " + bakiye);
	    
	}

		public void paraYatir(double miktar) {
			// TODO Auto-generated method stub
			
		}

		public void paraCek(double miktar) {
			// TODO Auto-generated method stub
			
		}
}
