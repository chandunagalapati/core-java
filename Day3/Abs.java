package Day3;

 abstract class An {
	 abstract void sound();
	 void eat() {
		 System.out.println("animal");
	 }

}
 class Dog extends An{
	 @Override
	 void sound() {
		 System.out.println("dog barks");
	 }
 }
 class Cat extends An{
	 @Override
	 void sound() {
		 System.out.println("cat barks");
	 
	 }
 }
 class Abs{
	 public static void main(String[] args) {
		 Dog d=new Dog();
		 d.sound();
		 
		 Cat c=new Cat();
		 c.sound();
		 c.eat();
	 }
 }
