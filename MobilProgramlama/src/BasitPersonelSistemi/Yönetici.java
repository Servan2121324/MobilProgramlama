package BasitPersonelSistemi;

public class Yönetici extends Personel implements İzinAlabilir ,  Caisan , ProjeCalısabiliir {
	
	 public void çaliş() {
		 System.out.println("Yönetici Çalışıyor  ");
	 }
 
	  public void izinal() {
		  System.out.println("yöentici izin haftada iki gün ");
	  }
	  
	  public void projecalis() {
			System.out.println("Yönetici  Projenin Sunmuuunu yapabilir ");
	  }
}
