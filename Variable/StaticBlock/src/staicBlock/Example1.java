package staicBlock;

public class Example1 {
	static int a;
	static {
		a=10;
		System.out.println("A:-"+a);
	}
	public static void main(String[] args) {
		System.out.println("MM is Executed");
		m1();
	}
		static void m1() {
			System.out.println("SM is executed");
		}
	}


