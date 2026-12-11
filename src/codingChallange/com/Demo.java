package codingChallange.com;

abstract class Animal{
	abstract void sound();
	void eat() {
		System.out.println("eating");
	}
}

class Dog extends Animal{

	@Override
	void sound() {
		// TODO Auto-generated method stub
		System.out.println("Bawk bawk");
	}
	
}

public class Demo {
	public static void main(String[] args) {
		Dog d = new Dog();
		
		d.sound();
		d.eat();
	}
	
}
