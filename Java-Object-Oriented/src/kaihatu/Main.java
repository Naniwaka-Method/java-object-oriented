package kaihatu;

public class Main {
	public static void main(String[] args) {
		Item item = new Item("やくそう", 10);
		System.out.println("道具名：" + item.name);
		System.out.println("価格：" + item.price + "ゴールド");
		
		Item item2 = new Item();
		System.out.println("道具名：" + item2.name);
		System.out.println("価格：" + item2.price + "ゴールド");
		
		Item item3 = new Item("キメラの翼",30);
		System.out.println("道具名：" + item3.name);
		System.out.println("価格：" + item3.price + "ゴールド");
		
		System.out.println("これまで生成した道具の数：" + Item.count);
	}
}
