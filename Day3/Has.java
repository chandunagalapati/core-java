package Day3;
import java.util.*;
public class Has {
	public static void main(String[] args) {
		Set<String> n=new HashSet<>();
		n.add("cat");
		n.add("animal");
		n.add("pig");
		n.add("puff");
		System.out.println( n);		
		System.out.println(n.contains("cat"));
		n.remove("puff");
		System.out.println(n);
		
		n.clear();
		System.out.println(n);
		System.out.println(n.isEmpty());
		
	}

}
