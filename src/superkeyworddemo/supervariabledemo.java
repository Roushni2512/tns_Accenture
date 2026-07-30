package superkeyworddemo;
class employees{
	String name ="roushni";
}
class trainer extends employees{
	String name ="roushni";
void display() {
	System.out.println("child name:"+name);
	System.out.println("parent name :"+super.name);
}
}
public class supervariabledemo {
	public static void main(String[] args) {
		trainer t =new trainer() ;
		t.display();
		
	}

}
