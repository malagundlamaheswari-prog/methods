package lambda;
import java.util.function.Predicate;
public class Demo8 {
	public static void main(String[] args) {
		java.util.function.Predicate<Integer> result=marks->marks>40;
		System.out.println("student1 "+result.test(20));
		System.out.println("student2 "+result.test(30));
		
	}

}
