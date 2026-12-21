package Genc;
class B<T,V>{
	private T name;
	private V age;
	public void setValue(T name,V age) {
		this.name=name;
		this.age=age;
	}
	public T getName() {
		return name;	
	}
	public V getAge() {
		return age;
	}

}
public class Grt{
	public static void main(String[] args) {
		B<String,Integer> b=new B<>();
		b.setValue("vasuz",100);
		System.out.println(b.getName());
		System.out.println(b.getAge());
	}
	
	
}


