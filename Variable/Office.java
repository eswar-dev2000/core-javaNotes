class Student 
{
	String Sname;
	int Sno;
	String Course;
	double Fee;
}
 class Collage 
 {
	 void display(){
		 Student s1=new Student();
		 s1.Sname="Eswar";
		 s1.Sno=102;
		 s1.Course="Core java";
		 s1.Fee=10000;
		  
		  System.out.println(s1.Sname);
		  System.out.println(s1.Sno);
		  System.out.println(s1.Course);
		  System.out.println(s1.Fee);
 }
 Student returnStudent(){
	 Student s2=new Student();
	 s2.Sname="Nag";
	 s2.Sno=12;
	 s2.Course="NET";
	 s2.Fee=13400;
	 
	 return s2;
 }
 }
 class Office
 {
	 public static void main(String args[])
	 {
		 Collage c1=new Collage();
		c1.display();
		c1.returnStudent();
		
 } }