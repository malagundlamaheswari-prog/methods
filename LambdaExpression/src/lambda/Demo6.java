package lambda;
interface chat{
	void show();
}

public class Demo6 {
	public static void main(String[] args) {
		chat c=new chat() {
		public void show() {
			System.out.println("i am mahi");
		}
	};
	c.show();
	}

}
