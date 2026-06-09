class Method
{
int a=10;
void m1(){
int a=20;
a=100;
System.out.println(a);
a=30;
}
public static void main(String args[]){
Method m=new Method();
int a=50;
System.out.println(a);
System.out.println(m.a);
m.m1();
}
}