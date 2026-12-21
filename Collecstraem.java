package java8;
import java.util.*;
import java.util.stream.Collectors;
public class Collecstraem {
public static void main(String[] args) {
	List<Integer> k=Arrays.asList(10,20,30,40,50,60,70,80,90);
	String r=k.stream().filter(n->n>38).map(String::valueOf).collect(Collectors.joining(" "));
	System.out.println(r);
}
	
	
	
	
}
