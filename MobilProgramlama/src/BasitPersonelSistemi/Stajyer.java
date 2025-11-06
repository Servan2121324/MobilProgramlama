package BasitPersonelSistemi;

public class Stajyer extends Personel implements Caisan, İzinAlabilir , ProjeCalısabiliir {
        
	public void çaliş() 
	{
		System.out.println("stajyer yeni çalışmaya başladı");
	}
	
	public void izinal() 
	{
            System.out.println("stajyer haftada bir gün izin ");
		
	}
	public void projecalis() 
	{
		System.out.println("Stajyer  Projenin Veri Tabanı kısmınnı yapabilir  ");
	}
}
