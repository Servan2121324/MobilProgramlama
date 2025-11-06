package BasitPersonelSistemi;

public class Yazilimci extends Personel implements İzinAlabilir, Caisan , ProjeCalısabiliir {
     
	
	public void çaliş() {
		
		System.out.println("Yazılmcı Çalışıyor ");
	}
	
	public void izinal() {
		 System.out.println("Yazilimci işten izin alabiliri");
	}
	
	public void projecalis() {
		System.out.println("Yazılmcı Projenin Frontend kısmını yapabilir  ");
	}

}
