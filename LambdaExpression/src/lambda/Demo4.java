package lambda;
interface calculator{
	int add(int a,int b);
}
public class Demo4 {
	public static void main(String[] args) {
		calculator c=(a,b)->{
			return a+b;
		};
		System.out.println(c.add(100,100));
	}

}
