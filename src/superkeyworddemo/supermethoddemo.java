package superkeyworddemo;
class company{
	void work() {
		System.out.println("employee us waiting :");
	}
}
class coworkingspace extends company{
	void work() {
		System.out.println("trainer is teaching java");
	}
	void display() {
		super.work();
			work();
		}
	}
public class supermethoddemo {
	public static void main(String[] args) {
		coworkingspace c=new coworkingspace();
		c.display();
	}

}
