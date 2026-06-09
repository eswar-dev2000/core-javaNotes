class Aor                                          
{                                                 
	static void add(int a,int b){                 
		int c=a+b;                                
		System.out.println(c);                    
}                                                 
static void sub(int a,int b){                     
	int c=a-b;                                    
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
class Test_AoReturn                                     
{                                                 
	public static void main(String args[]){       
		Aor.add(20,5);                             
		Aor.sub(20,5);                             
		int MULRES=Aor.mul(2,5);                              
	}                                             
}                                                 