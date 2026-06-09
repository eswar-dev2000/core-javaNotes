package com.nit.hk;

import java.util.Scanner;

public class M1Thread extends Thread{
	@Override
	public void run() {
		Example.m1();
	}
}

class M2Thread extends Thread {
	@Override
	public void run() {
		Example.m2();
	}
}

class M3Thread extends Thread {
	@Override
	public void run() {
		Example.m3();
	}
	public class Example {
		public static void m1() {
			System.out.println("m1 is execution start");
			System.out.println("m1 is execution end");
		}
		
		public static void m2() {
			System.out.println("\nm2 is execution start");
			Scanner scn = new Scanner(System.in);
			
			System.out.print("Enter name: ");
			String name = scn.nextLine();
			
			System.out.println("m2 is execution end");
			
		}
		public static void m3() {
			System.out.println("\nm3 is execution start");
			System.out.println("m3 is execution end");
		}


public class Eswar {
	public static void main(String[] args) {
		System.out.println("main start");
		
		M1Thread mt1 = new M1Thread();
		M2Thread mt2 = new M2Thread();
		M3Thread mt3 = new M3Thread();
		
		mt1.start();
		mt2.start();
		mt3.start();
		
		System.out.println("main end");
	}
}
}
}