package com.nit.hk;

public class Example1 {
	public static void main(String[] args) {
		System.out.println("main Start");
		Thread1 th=new Thread1();
		th.start();
		System.out.println("Main Stop");
		
	}

}
