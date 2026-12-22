package Day6;

public class Exceptional {
	public static void main(String[] args) {
		try{ 
			int a=10;
		
		int b=0;
		int c=a/b;
		System.out.println(c);
	}
		catch(Exception e) {
			System.out.println("error");
			System.out.println(e.getMessage());
		}

}
	}
