package Day4;
import java.util.*;
public class LinkedH {
public static void main(String[] args) {
	LinkedHashMap<Integer,String> l=new LinkedHashMap<>();
	l.put(1,"chandu");
	l.put(2,"jeevan");
	l.put(3,"punith");
	l.put(4,"mohan");
	Object[] keys=l.keySet().toArray();
	for(int i=0;i<keys.length;i++) {
		Integer key=(Integer)keys[i];
		String value=l.get(key);
		System.out.println("Id "+key+" name "+value);

	}
	
	
	
	
	
}
	
	
	
	
	
}
