package Day6;
import java.util.function.Consumer;
public class Staticconsumer {
	static void dis(String name) {
		System.out.println(name);
	}
	public static void main(String[] args) {
		Consumer<String> c=Staticconsumer::dis;
		c.accept("chandu");
	}

}
