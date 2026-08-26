package kaihatu;

import java.util.Random;

public class Cleric {
	String name;
	int hp = 50;
	static final int MAX_HP = 50;
	int mp = 10;
	static final int MAX_MP = 10;
	
	Cleric(String name,int hp,int mp) {
		this.name = name;
		this.hp = hp;
		this.mp = mp;
	}
	
	Cleric(String name,int hp){
		this(name, hp, MAX_MP);
	}
	
	Cleric(String name){
		this(name, MAX_HP,MAX_MP);
	}
	
	public void selfAid() {
		this.mp -= 5;
		this.hp = this.MAX_HP;
		System.out.println(this.name + "は、セルフエイドを唱えた！");
		System.out.println("HPが最大まで回復した");
	}
	
	public int pray(int sec) {
		Random rand = new Random();
		
		int recover = sec + rand.nextInt(3);
		
		int recoverActual = Math.min(this.MAX_MP - this.mp, recover);
		
		this.mp += recoverActual;
		
		System.out.println(this.name + "は、" + sec + "秒間天に祈った！");
		System.out.println("MPが" + recoverActual + "回復した！");
		
		return recoverActual;
	}
	
	
}
