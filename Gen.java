package Genc;
class Box<T>{
private T value;
public void setValue(T value) {
	this.value=value;
}
public T  getValue() {
	return value;
}
}
public class Gen{
	public static void main(String[] args) {
		Box<Integer> l=new Box<>();
		l.setValue(100);
		System.out.println(l.getValue());
		Box<String> l2=new Box<>();
		l2.setValue("chandu");
		System.out.println(l2.getValue());

	}
}




