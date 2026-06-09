class Student
{
	String Sname;
	int Sno;
	String Course;
	double Fees;
}
class Collage
{
	void m1(){
	Student s1=new Student();
	s1.Sname="ESWAR";
	s1.Sno=1;
	s1.Course="Core java";
	s1.Fees=20000;
	
	System.out.println("S1 Object values:");
	System.out.println("S1.Sname:" +s1.Sname);
	System.out.println("S1.Sno:" +s1.Sno);
	System.out.println("S1.Course :"  +s1.Course);
	System.out.println("S1.Fees :" +s1.Fees);
	}
	Student m2(){
		Student s2=new Student();
		s2.Sname="Paramesh";
		s2.Sno=2;
		s2.Course="CSS";
		s2.Fees=25000;
		
		return s2;
}
}
class FrontOffice
{
	public static void main(String args[])
	{
		Collage c1=new Collage();
		c1.m1();
		Student r=c1.m2();
		System.out.println("S2 Objects values");
		System.out.println("s2.sname:" +r.Sname);
		System.out.println("s2.Sno:" +r.Sno);
		System.out.println("s2.Course:" +r.Course);
		System.out.println("s2.Fees:" +r.Fees);
	
		
}
}
