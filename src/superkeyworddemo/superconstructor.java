package superkeyworddemo;
class employee {
	employee(){
		System.out.println("welcome to java");
		
	}
}
class developer extends employee{
	developer(){
		super();
		System.out.println("welcome to python");
	}
}

public class superconstructor {
public static void main(String[] args) {
	developer d =new developer();
}
}
