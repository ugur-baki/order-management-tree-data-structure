public class OrderTree {
	Node root;

	public OrderTree() {
		this.root = new Node("root");
	}
//----------------------------------------------------------------
//ekleme
	public void addOrder(String[] products) {
		if (isValidOrder(products)) {// sipariş hatalı mı kontrolü
			addOrderRec(root, products, 0);
		} else
		System.out.println("Hatalı sipariş");

	}

	private void addOrderRec(Node node, String[] products, int index) {
		if (index >= products.length) // döngüyü bitirmek için control
			return;

		String product = products[index]; // sırayla dizideki elemanlar
		Node child = node.children.get(product);// Hashmap de var mı diye bakılıyor

		if (child == null) { // yoksa ekleniyor
			child = new Node(product);
			node.children.put(product, child);
			child.parent=node;
		} else {// varsa sayısı artırılıyor
			child.counter++;
		}
		addOrderRec(child, products, index + 1);
	}

	private boolean isValidOrder(String[] products) {// aynı üründen girildi mi kontrolü
		for (int i = 0; i < products.length; i++) {
			for (int j = i + 1; j < products.length; j++) {
				if (products[i].equals(products[j])) {
					return false;
				}
			}
		}
		return true;
	}

//----------------------------------------------------------------------------
//silme
	public void removeOrder(String[] products) {
		if (checkOrder(products)) {// silmek istenilen sipariş var mı kontrolü
			removeOrderRec(root, products, 0);
		} else
			System.out.println("Böyle bir sipariş yok");
	}

	public boolean checkOrder(String[] products) {
		if (findLastNode(root, products, 0) != null) {//girilen ürünlerden oluşan bir zincir yoksa null 
			return checkChildrenNumbers(products); //zincirin son elemanının çocuk sayısına bakarak böyle bir sipariş var mı öğreniliyor
		}
		return false;
	}
	
	private Node findLastNode(Node node, String[] products, int index) {// girilen dizideki ürünlerden oluşan bir zincir varsa son elemanı döndürüyor
		if (index == products.length) {
			return node;
		}

		String product = products[index];
		Node child = node.children.get(product);

		if (child == null) {
			return null;
		}
		return findLastNode(child, products, index + 1);
	}

	public boolean checkChildrenNumbers(String[] products) {// dizideki son elemanın çocuklarına bakıyor
		Node targetNode = findLastNode(root, products, 0);

		// dizideki son elemanın çocuklarının toplamı kendisine eşit mi , değil mi ?
		int childrenTotal = 0;
		for (Node child : targetNode.children.values()) {
			childrenTotal += child.counter;
		}

		if (targetNode.counter == childrenTotal)// böyle bir sipariş yok
			return false;
		else// böyle bir sipariş var
			return true;
	}

	private void removeOrderRec(Node node, String[] products, int index) {// silme işlemi eklemeyle benzer
		if (index >= products.length)
			return;

		String product = products[index];
		Node child = node.children.get(product);

		child.counter--;
		if (child.counter == 0)
			node.children.remove(product);
		removeOrderRec(child, products, index + 1);
	}
//------------------------------------------------
//sorgulama

	public int queryOrders(String[] products) {
		return queryOrdersRec(root, products);
	}
	
	private int queryOrdersRec(Node node, String[] products) {
		if (node == null) {
			return 0;
		}

		int count=0;

		if (node.product.equals(products[products.length-1])) { //eğer şu anki düğüm sorgulama listesindeki son ürüne eşitse
			if (areValidProducts(node, products)) { //son ürünün atalarında diğer listedeki ürünler var mı
				count += node.counter; //son ürünün sipariş sayısı kadar sayacı arttır
				
			}
		}
	
		for (Node child : node.children.values()) { //bütün düğümlerde recursive olarak dolaşma
			count += queryOrdersRec(child, products);
		}
	
		return count;
	}

	private boolean areValidProducts(Node node, String[] products) {//girilen düğümün atalarında products dizisindeki tüm ürünler var mı
		int counter=0;

		while(node!=root) //node'dan root'a doğru gidiyoruz, root'a ulaşınca sorgulama bitecek
		{
			for (String product : products) {
				if(node.product.equals(product))
				{
					counter++;
				}
			}
			node=node.parent;
		}

		if(counter>=products.length)//dizideki eleman sayısı kadar ürün birbirine eşit çıktıysa
			return true;
		else
			return false;
	}
//-----------------------------
//yazdırma
	public void print() { 
		printRec(root, 0);
	}

	private void printRec(Node node, int deepness) {// yazdırma fonksiyonu
		if (!node.product.equals("root")) {
			for (int i = 0; i < deepness * 4; i++) {
				System.out.print(" ");
			}
			System.out.println("-" + node.product + "(" + node.counter + ")");
		} else {
			System.out.println(node.product);
		}

		for (Node n : node.children.values()) {
			printRec(n, deepness + 1);
		}
	}
}
