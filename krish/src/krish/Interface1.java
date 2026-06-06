package krish;
interface A{
	void pay();
	default void display() {
		System.out.println("hi from a");
	}
}
interface B {
	void pay();
	default void display() {
		System.out.println("hi from b");
	}
}
class UPI implements A,B{
	public void display() {
		System.out.println("hi from upi");
		A.super.display();
		B.super.display();
	}
	public void pay () {
		System.out.println("Payment done by UPI");
	}
}
public interface Interface1 {
	public static void main(String[] args) {
		UPI user = new UPI();
		user.pay();
		user.display();
	}

}
