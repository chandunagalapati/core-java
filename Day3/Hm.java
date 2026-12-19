package Day3;

import java.util.*;

public class Hm {
	public static void main(String[] args) {
		Map<Integer,String>s=new HashMap<>();
		s.put(1,"vaibav");
		s.put(2,"virat");
		s.put(3,"dhoni");
		System.out.println(s);
		System.out.println(s.containsKey(1));
		System.out.println(s.containsValue("vaibav"));	
		System.out.println(s.size());
		s.remove(2);
		System.out.println(s);
		
	}

}
