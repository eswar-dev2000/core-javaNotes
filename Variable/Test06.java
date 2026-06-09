class Test06 {											//Case #1: no exception raised 
	public static void main(String[] args) {				/* 1 2 3 4 8  NT */
		System.out.println(1);
		try{											//Case #2: exception is raised before try at stmt1
			System.out.println(2);						//and catch block is matched
			System.out.println(3/0);						/* Exception msg  ANT*/
			System.out.println(4);
														//Case #3: exception is raised in try at stmt3
		}catch(ArithmeticException e) {					//and catch block is matched
			System.out.println(5);							/* 1 2 5 6 7 8 NT*/
			System.out.println(6/0);
			System.out.println(7);						//Case #4: exception is raised in try at stmt 3
														//and catch block is not matched
		}													/* 1 2 exception msg ANT */
		System.out.println(8);
	}													//Case #5: exception is raised in try at stmt 3
}														//catch block is matched, again exception is 
														//raised in catch block at stmt 6 and 
														//the catch is matched
	