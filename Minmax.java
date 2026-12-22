package Day6;
import java.util.*;
public class Minmax {

	public static void main(String[] args) {
		List<Integer> n=Arrays.asList(1,9,10,100,18);
		int min=n.stream().min(Integer::compareTo).orElseThrow();
		System.out.println(min);
		int max=n.stream().max(Integer::compareTo).orElseThrow();
		System.out.println(max);
				
	}
}
