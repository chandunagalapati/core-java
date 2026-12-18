package chandusvpp;

class Pa{
	int number=100;
	void display() {
		System.out.println("running");
	}
}
class Ch extends Pa{
	int number=200;
	void show() {
		System.out.println(super.number);
		super.display();
	}
}
class Inher{
	public static void main(String[] args) {
		Ch b=new Ch();
		b.show();
	}
}