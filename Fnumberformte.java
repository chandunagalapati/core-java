package Day7;

public class Fnumberformte {
	public static void main(String[] args) {
		try {
			String name="chandu varma";
			int n=Integer.parseInt(name);
			System.out.println(n);
		}
		catch(NumberFormatException e) {
			System.out.println("no number is present");
			System.out.println(e.getMessage());
		}
	}

}
