import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class main {
	
	public static void console() {
		System.out.println("Sipariş eklemek için 1");
		System.out.println("Sipariş iptal etmek için 2");
		System.out.println("Sipariş durumunu sorgulamak için 3");
		System.out.println("Mevcut siparişleri görmek için 4");
		System.out.println("Çıkış yapmak için 5 giriniz:");
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		OrderTree tree = new OrderTree();
		
		System.out.println("Sayfamıza hoşgeldiniz !!\n");
		
		while (true) {
			console();
			int secim = sc.nextInt();

			if (secim == 1) {//ekleme kısmı
				
				sc.nextLine();
				System.out.print("Eklemek istediğiniz siparişinizi ',' ile ayırarak giriniz: ");
				String order = sc.nextLine();
				order = order.toLowerCase();
				
				String[] products = order.split(",");
				Arrays.sort(products);
				
				tree.addOrder(products);
				System.out.println();
			}

			else if (secim == 2) {//çıkarma kısmı
				sc.nextLine();
				System.out.print("Çıkarmak istediğiniz siparişi ',' ile ayırarak giriniz: ");
				String order = sc.nextLine();
				order = order.toLowerCase();
				
				String[] products = order.split(",");
				Arrays.sort(products);
				
				tree.removeOrder(products);
				System.out.println();
			} 

			else if (secim == 3) {//sorgulama kısmı 
				sc.nextLine();
				System.out.print("Sorgulamak istediğiniz ürünleri ',' ile ayırarak giriniz: ");
				String order = sc.nextLine();
				order = order.toLowerCase();
				
				String[] products = order.split(",");
				Arrays.sort(products);
				
				System.out.println(tree.queryOrders(products));
			} 

			else if (secim == 4) {//yazdırma kısmı
				tree.print();
			}
			
			else if (secim == 5) {//bitirme kısmı
				System.out.println("Sayfa kapatılıyor!!");
				break;
			}

			else if (secim == 6) {//girilen sayı kadar rastgele (geçerli ya da geçersiz) sipariş eklemek için (consoleda görünmüyor ama debug için kullanılabilir)
				
				Random rn = new Random();

				String[] productList= {"armut","elma","nar","kiraz","muz","seftali","uzum","mandalina"};
				System.out.println("Kaç adet rastgele sipariş oluşturulsun ?");
				int number= sc.nextInt();
				for (int k = 0; k < number; k++) {

					int randomLength = rn.nextInt(1,productList.length);
					String[] products = new String[randomLength];

					for (int i = 0; i < randomLength; i++) {
						int randomProduct = rn.nextInt(0,productList.length);
						products[i]= productList[randomProduct];
					}

					for (String string : products) {
						System.out.print(string+" ");
						
					}
					System.out.println();

					Arrays.sort(products);
					tree.addOrder(products);
					System.out.println("-------------------------");
				}
				
			}
			
			else {//hata önleme kısmı
				System.out.println("Geçersiz işlem girdiniz!! Tekrar deneyiniz\n ");
			}
		}
		sc.close();
	}

}
