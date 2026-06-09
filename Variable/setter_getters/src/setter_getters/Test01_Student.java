package setter_getters;

public class Test01_Student {

	public static void main(String[] args) {
		Student s=new Student();
		System.out.println(s);
		s.setSname("Ram");
		s.setSid(101);
		s.setFee(5000);
		
		//System.out.println(s);
	//without toString method we have to call like this
		System.out.println(s.getSname());
		System.out.println(s.getInt());
		System.out.println(s.getFee());
		//now i want modify the values s object
		s.setSname("ESWAR");
		s.setSid(27);
		s.setFee(9000);
		System.out.println(s.getSname());
		System.out.println(s.getInt());
		System.out.println(s.getFee());
		//now we will get old replace with new values
	}

}
