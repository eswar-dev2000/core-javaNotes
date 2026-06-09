package staicBlock;

public class Exam {
	static int a;
	
	static {
		System.out.println("SB");
		a=50;
	}
	public static void main(String[] args) {
		System.out.println("MM");
		System.out.println(a);
	}
	

}
