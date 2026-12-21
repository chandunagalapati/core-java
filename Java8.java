package java8;

public class Java8 {

	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("chandu is good boy");
			
		};
		Thread k=new Thread(r);
		k.start();
		
		
	}
	
	
	
}
