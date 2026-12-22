package lambda;
interface calc{
	int add(int a,int b);
}
public class Demo5 {
	public static void main(String[] args) {
		calc C=(a,b)-> a+b;
			System.out.println(C.add(10, 10));
		}
	}
