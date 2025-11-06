package PersonelYönetimSistemi;

public class Main {
	
	private static final Personel YazılımUzmanı = null;
	private static final Personel İnsanKaynaklarıPersoneli = null;
	private static final Personel Stajyer = null;

	public static void main(String[] args) {
		YazılımUzmanı yazılımUzmanı = new YazılımUzmanı();
		yazılımUzmanı.setAd("şervan");
		yazılımUzmanı.setYas(22);
		yazılımUzmanı.setAlan("Yazılım Mühendisliği");
		yazılımUzmanı.setBilgi("programlama bilgisi var " );
		System.out.println(yazılımUzmanı.getAd());
		System.out.println(yazılımUzmanı.getYas());
		System.out.println(yazılımUzmanı.getalan());
		System.out.println(yazılımUzmanı.getBilgi());
		yazılımUzmanı.çaliş();
		
		System.out.println("-----------------------");
		
		İnsanKaynaklarıPersoneli insanKaynaklarıPersoneli = new İnsanKaynaklarıPersoneli();
		insanKaynaklarıPersoneli.setAd("Berdan ");
		insanKaynaklarıPersoneli.setYas(21);
		insanKaynaklarıPersoneli.setAlan("insan kaynakları");
		insanKaynaklarıPersoneli.setBilgi("depertman yönetimi bilgisivar");
		System.out.println(insanKaynaklarıPersoneli.getAd());
		System.out.println(insanKaynaklarıPersoneli.getYas());
		System.out.println(insanKaynaklarıPersoneli.getalan());
		System.out.println(insanKaynaklarıPersoneli.getBilgi());
		insanKaynaklarıPersoneli.çaliş();
		
		System.out.println("-------------------");
		
		Stajyer stajyer = new Stajyer();
		stajyer.setAd("seyit");
		stajyer.setYas(20);
		stajyer.setAlan("stajyer");
		stajyer.setBilgi("okul bilgisi var");
		System.out.println(stajyer.getAd());
		System.out.println(stajyer.getYas());
		System.out.println(stajyer.getalan());
		System.out.println(stajyer.getBilgi());
		stajyer.çaliş();
		
		
		}
}
