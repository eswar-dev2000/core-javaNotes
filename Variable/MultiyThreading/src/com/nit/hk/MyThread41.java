package com.nit.hk;

public class MyThread41 extends Thread {
	@Override
	public void run() {
		System.out.println("run start");
		for(int i=1; i<=20; i++) {
			System.out.println("run: "+ i);
		}
		System.out.println("run end");
	}
}
