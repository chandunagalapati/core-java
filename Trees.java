package Day4;
import java.util.*;
public class Trees {
	public static void main(String[] args) {
		TreeSet<Integer> l=new TreeSet<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(100);
		System.out.println(l);
		System.out.println(l.getFirst());
	
		System.out.println(l.first());
		System.out.println(	l.higher(20));
		l.higher(20);
		
		
		
		
	}

}
