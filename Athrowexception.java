package Day7;

public class Athrowexception {
	public static void main(String[] args) {
		int b=19;
		if(b<18) {
			throw new ArithmeticException("not to vote");
		}
		System.out.println("eligible to vote");
	}

}
