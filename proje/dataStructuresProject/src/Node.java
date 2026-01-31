
import java.util.HashMap;

public class Node {
	String product;
	int counter;
	Node parent;
	HashMap<String,Node> children ;
	
	public Node(String product) {
		this.product = product;
		counter = 1;
		children = new HashMap<>();
		parent=null;
	}

}
