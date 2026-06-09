class SNsv
{
	static int a=10;
	static int b=20;
	
	int x=30;
	int y=40;
}
class Static_NonStatic
{
	public static void main(String args[])
	{
		SNsv s1=new SNsv();
		SNsv s2=new SNsv();
		System.out.println(s1.a);
		System.out.println(s1.b);
		System.out.println(s1.x);
		System.out.println(s1.y);
		System.out.println(s2.a);
		System.out.println(s2.b);
		System.out.println(s2.x);
		System.out.println(s2.y);
		s1.a=70;
		s1.b=88;
		s1.x=99;
		s1.y=44;
		System.out.println(s1.a);
		System.out.println(s1.b);
		System.out.println(s1.x);	
		System.out.println(s1.y);
		System.out.println(s2.a);
		System.out.println(s2.b);
		System.out.println(s2.x);
		System.out.println(s2.y);
	}
}