package lambda;
import java.util.stream.*;
public class streammethod2 {
	public static void main(String[] args) {
		Stream<String> s=Stream.of("java","react","flutter");
		s.forEach(System.out::println);
	}

}
