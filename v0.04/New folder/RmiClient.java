import java.rmi.*;
class RmiClient{
	public static void main(String arg[])throws Exception{
		
		Calculation ob=(Calculation)Naming.lookup("rmi://localhost/:1099/ali");
		
		int r=ob.add(10,5);
		
		System.out.println("Addition is: "+r);
		
	}
}