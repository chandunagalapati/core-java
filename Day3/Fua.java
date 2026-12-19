package Day3;
import java.util.*;
public class Fua {
	public static void  main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("chandu");
		s.add("jeevan");
		s.add("punith");
		s.add("mohan");
		s.add("sreenu");
		System.out.println("students : "+s);
		System.out.println(s.get(0));
		s.set(3, "gokul");
		System.out.println(s);
		s.remove(3);
		System.out.println(s);
		System.out.println(s.contains("chandu"));
		System.out.println(s.size());
	}

}
 