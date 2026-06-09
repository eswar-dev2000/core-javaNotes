class Ao
{
	static void add(int a,int b){
		int c=a+b;
		System.out.println(c);
}
static void sub(int a,int b){
	int c=a-b;
	System.out.println(c);
}
static void mul(int a,int b){
	int c=a*b;
	System.out.println(c);
}
static void div(int a,int b){
	int c=a/b;
	System.out.println(c);
}
}
class Test_Ao
{
	public static void main(String args[]){
		Ao.add(20,5);
		Ao.sub(20,5);
		Ao.mul(20,5);
		Ao.div(20,5);
	}
}