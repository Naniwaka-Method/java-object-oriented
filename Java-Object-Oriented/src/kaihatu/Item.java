package kaihatu;

public class Item {
	String name;
	int price;
	static int count = 0;
	
	Item(String name,int price) {
		this.name = name;
		this.price = price;
		count++;
	}
	
	Item(){
		this("ダミー", 0);
	}
}
