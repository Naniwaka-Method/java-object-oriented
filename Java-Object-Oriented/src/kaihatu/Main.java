package kaihatu;

public class Main {
	public static void main(String[] args) {
		Cleric c = new Cleric();
		c.name = "アサカ";
		c.selfAid();
		c.selfAid();
		c.pray(5);
		
		System.out.println("現在のHPは" + c.hp + "です。");
		System.out.println("現在のMPは" + c.mp + "です。");
	}
}
