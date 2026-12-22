package lambda;
import java.util.function.Consumer;
public class consumer {
	public static void main(String[] args) {
		Consumer<String> s=name -> 
		System.out.println("student "+ name);
		Consumer<Integer> s1=marks ->
		System.out.println("student "+ marks);
		s.accept("chandan ");
		s1.accept(12 );
	}

}
