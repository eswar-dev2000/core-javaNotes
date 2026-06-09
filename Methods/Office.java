class Employee
{
	String Ename;
	int Eid;
	String Dept;
	 double Salary;
	    
		void display()
	{ 
			System.out.println(Ename);
			System.out.println(Eid);
			System.out.println(Dept);
			System.out.println(Salary);
	}
	
}
class Office
{
	public static void main(String args[])
	{ 
		Employee e1= new Employee();
		e1.Ename="ESWAR";
		e1.Eid=103;
		e1.Dept="Core java";
		e1.Salary=12000;
		e1.display();
		System.out.println("==================");
		Employee e2= new Employee();
		e2.Ename="Harshitha";
		e2.Eid=102;
		e2.Dept="Ad java";
		e2.Salary=123456;
		e2.display();
}
}