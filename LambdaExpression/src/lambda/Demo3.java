package lambda;
interface Message{
	void display(String name);
}

public class Demo3 {
	public static void main(String[] args) {
		Message m= name->{
			System.out.println("Welcome to "+name);
		};
		m.display("java");
		}
	}
