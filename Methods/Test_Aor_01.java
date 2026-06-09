class  Aor_01
{
	static void add(int a,int b){
		int c=a+b;
		System.out.println(c);
	}
	static void sub(int a,int b){
		int c=-b;
		System.out.println(c);
	}
	static int mul(int a,int b){
		int c=a*b;
		return c;
	}
	static int div(int a,int b){
		int c=a/b;
		return c;
	}
}
class Test_Aor_01
{
	public static void main(String args[]){
		Aor.add(20,10);
		Aor.sub(20,10);
		int mulres=Aor.mul(20,4);
		int divres=Aor.div(20,2);
		System.out.println(mulres);
		System.out.println(divres);
		
	}
}
