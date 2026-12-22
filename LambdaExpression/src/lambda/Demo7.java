package lambda;
import java.util.*;
import java.util.function.Predicate;
public class Demo7 {
	public static void main(String[] args) {
		Predicate<Integer> checkEven = n -> n % 2 == 0;
		System.out.println(checkEven.test(10));
		System.out.println(checkEven.test(35));
		
	}

}
