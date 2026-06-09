package contructor;

public class Example {
	int x;
	int y;
	public Example(){
		System.out.println("No param constructor is Started");
		this.x=x;
		this.y=y;
		System.out.println("No param constructor is Executed");
	}
	public Example(int x,int y) {
		System.out.println("param constructor is Started");
		this.x=x;
		this.y=y;
		System.out.println("param constructor is Executed");
	}
	public void display() {
		System.out.println("X:-"+x);
		System.out.println("Y:-"+y);
	}
		
	}


