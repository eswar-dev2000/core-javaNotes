class Sa{
int a=10;
void m1(){
//System.out.println(a);
int a=20;
System.out.println(a);

}
public static void main(String args[]){
Sa q=new Sa();
System.out.println(q.a);
q.m1();


}
}