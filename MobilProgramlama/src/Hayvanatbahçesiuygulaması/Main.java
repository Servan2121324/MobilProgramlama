package Hayvanatbahçesiuygulaması;

public class Main {

	public static void main(String[] args) {
	   Kedi kedi = new Kedi();
	   kedi.setAd("fekir");
	   kedi.setYas(3);
	   kedi.setTür("kedi");
	   System.out.println("Kedi adı : " + kedi.getAd());
	   System.out.println("kedi yaşı : " + kedi.getYas());
	   System.out.println("kedi türü : " + kedi.getTür());
	   kedi.sesçikar();
	   
	   System.out.println("---------------------");
	   
	   Kopek kopek = new Kopek();
	   kopek.setAd("karabaş ");
	   kopek.setYas(3);
	   kopek.setTür("kopek");
	   System.out.println("kopek adı : " + kopek.getAd());
	   System.out.println("kopek yaşı : " + kopek.getYas());
	   System.out.println("kopek türü : "  + kopek.getTür());
	   kopek.sesçikar();
	   
	  

	}

}
