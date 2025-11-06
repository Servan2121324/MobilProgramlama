package Hayvanatbahçesiuygulaması;

public class Hayvan {
	
	private String ad;
	
	private int yas;
	
	private String tür;

	public String getAd() {
		return ad;
	}

	public void setAd(String ad) {
		this.ad = ad;
	}

	public int getYas() {
		return yas;
	}

	public void setYas(int yas) {
		this.yas = yas;
	}

	public String getTür() {
		return tür;
	}

	public void setTür(String tür) {
		this.tür = tür;
	}
	
	public void sesçikar() {
		System.out.println("Hayvan Ses Çıkarıyor");
	}

}
