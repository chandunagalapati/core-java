package Genc;
interface Data<T>{
	 public void dis(T value);		
}
class MyData<T> implements Data<T>{
	public void dis(T value) {
	System.out.println(value);
}

}


public class Gi {
	public static void main(String[] args) {
		MyData<Integer> ob=new MyData<>();
		ob.dis(100);
		MyData<String> ob2=new MyData<>();
		ob2.dis("chandu");
	}

}
