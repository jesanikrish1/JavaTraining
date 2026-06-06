package krish;
abstract class Animal {
	int no_of_legs;
	String colour;
	String modes_of_food;
	
	void eat() {
		System.out.println("Eating Time.....Do not Disturb");
	}
	void sleep() {
		System.out.println("Sleeping....");
	}
	abstract void speak();
}
class Rabbit extends Animal{
	void speak() {
		System.out.println("Rabbit is saying.....Something");
	}
	void jump() {
		System.out.println("Rabbit is Jumping");
	}
}
abstract class Bird extends Animal{
	void fly() {
		System.out.println("Panchi bna mstudu...Gagan mei");
	}
	void migrate() {
		System.out.println("Migrating");
	}
	abstract void DisplayName();
}
class koyal extends Bird {
	void speak() {
		System.out.println("koooo....");
	}
	void DisplayName() {
		System.out.println("Koyal Ji");
	}
}

public class abstract1 {
	public static void main(String[] args) {
		Rabbit chiku = new Rabbit();
		chiku.jump();
		chiku.eat();
		chiku.colour="White with Black patches";
		
	}
}