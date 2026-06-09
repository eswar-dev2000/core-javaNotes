package staicBlock;

public class Example {
	static {
		System.out.println("SB is Execcuted");
	}
	static void m1() {
		System.out.println("SM is Executed");
	}
	public static void main(String[] args) {
		System.out.println("MM is Executed");
		Example e=new Example();
		e.m1();
	}

}
