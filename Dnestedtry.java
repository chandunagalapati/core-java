package Day7;

public class Dnestedtry {
	public static void main(String[] args) {
		try {
			System.out.println("outer try");
			try {
				int a=10%7;
				System.out.println(a);
			}
			catch(ArithmeticException e) {
				System.out.println(e.getMessage());
			}
		int [] arr= {10,20,30};
		System.out.println(arr[4]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
