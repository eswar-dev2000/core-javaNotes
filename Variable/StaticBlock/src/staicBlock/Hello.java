package staicBlock;

public class Hello {
//public static void main(String[] args) {
	public static void main(String[] args) {
		System.out.println("From main result: "+ m1());
	}
	static int m1() {
		System.out.println("Before try");
		//System.out.println(10/0);
		
		try{
			System.out.println("In try");				
			//System.out.println(10/0);
			//System.out.println(Integer.parseInt("a"));
			return 10;
			//System.exit(0);			
		
//			catch(ArithmeticException e) {
//			System.out.println("In catch");
//			
//		
		
	}
}



