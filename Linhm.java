package Day4;
import java.util.*;
public class Linhm {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> l=new LinkedHashMap<>();
		
		l.put(1,"sreenu");
		l.put(11,"goku");
		l.put(12,"jeevan");
		l.put(13,"punith");
		l.put(14,"virat");
		System.out.println(l);
		System.out.println(l.containsKey(11));
		System.out.println(l.containsValue("virat"));
		System.out.println(l.size());
		System.out.println(l.getOrDefault(12,"not found"));
		l.remove(12);
		
	l.replace(1,"chandu");
		System.out.println(l);
		
		
		System.out.println(l.get(14));
		l.clear();
		System.out.println(l);
		
		System.out.println(l.isEmpty());
		
	}

}
