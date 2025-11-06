package BasitPersonelSistemi;

public class Main {
  
	 public static void main(String[] args) {
		 
		 Personel personel1 = new Yazilimci();
		 Personel personel2 = new Yönetici();
		 Personel personel3 = new Stajyer();
		 
		 
		 personel1.setad("şervan");
		 personel1.setyas(21);
		 personel1.setmaas(200000);
		 personel1.setdepartman("Siber Güvenlik");
		 System.out.println(personel1.getad());
		 System.out.println(personel1.getyas());
		 System.out.println(personel1.getmaas());
		 System.out.println(personel1.getdepartman());
		 personel1.çaliş();
		 personel1.izinal();
		 personel1.projecalis();
		 
		 System.out.println("-------------------");
		 
		 personel2.setad("berdan");
		 personel2.setyas(22);
		 personel2.setmaas(100000);
		 personel2.setdepartman("Personel Müdürü");
		 System.out.println(personel2.getad());
		 System.out.println(personel2.getyas());
		 personel2.çaliş();
		 personel2.izinal();
		 personel2.projecalis();
		 
		 System.out.println("------------------");
		 
		 personel3.setad("Seyit");
		 personel3.setyas(18);
		 personel3.setmaas(50000);
		 personel3.setdepartman("Veri Tabanı İşlemleri");
		 System.out.println(personel3.getad());
		 System.out.println(personel3.getyas());
		 System.out.println(personel3.getmaas());
		 System.out.println(personel3.getdepartman());
		 personel3.çaliş();
		 personel3.izinal();
		 personel3.projecalis();
		 
	 }
}
