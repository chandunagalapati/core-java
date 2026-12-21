package Day4;
import java.util.*;
public class LinL {
	public static void main(String[] args) {
		LinkedList<String> l=new LinkedList<>();
		l.add("chandu");
		l.add("vaibav");
		l.add("virat");
		l.addFirst("sreenu");
		l.addLast("goku");
		System.out.println(l);
		l.remove("virat");
		System.out.println(l);
		
	}
	

}
