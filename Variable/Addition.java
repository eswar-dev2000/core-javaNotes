class Addition{
	static void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public static void main(String args[]){
		System.out.println("Main start");
		Addition.add(67,78);
		Addition.add(77,45);
		Addition.add(143,3422);
		Addition.add(123,432);
		System.out.println("Main End");
	}
}