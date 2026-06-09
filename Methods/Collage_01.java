class Student 
{ 
	String Sname;
	 int Sno; 
	 String Course; 
	 double Fee;
	 void display(){
		 System.out.println(Sname);
		 System.out.println(Sno);
		 System.out.println(Course);
		 System.out.println(Fee);
	 }
}
class Collage_01
{
	public static void main(String args[])
	{
		Student s1= new Student();
		s1.Sname="Eswar"; 
		s1.Sno= 1; 
		s1.Course="Core java";
		s1.Fee=12000;
		s1.display();
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		Student s2= new Student();
		s2.Sname="Dhyam";
		s2.Sno=2;
		s2.Course="Ad java";
		s2.Fee=12300;
		s2.display();
		
	}
}