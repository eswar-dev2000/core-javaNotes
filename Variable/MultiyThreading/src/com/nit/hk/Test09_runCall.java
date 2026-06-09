package com.nit.hk;

public class Test09_runCall {
	public static void main(String[] args) {
		System.out.println("main start");
		
		MyThread41 mt1 = new MyThread41();
		mt1.run(); //executed immediately by pausing main method execution
					//sequential flow of execution, CuTh is not created

		for(int i=1; i<=20; i++) {
			System.out.println("main: "+ i);
		}
		
		System.out.println("main end");
	}
}
