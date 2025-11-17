import java.rmi.*;
import java.rmi.server.*;

class RmiClient{
	public static void main(String arg[])throws Exception{
		Ref ob=(Ref)Naming.lookup("ali");
		
		Box ob1=new Box();
		
		ob1.feet=10;
		ob1.inch=10;
		
		ob.change(ob1);
		
		
		System.out.println("feet: "+ob1.feet);
		System.out.println("inch: "+ob1.inch);
		
		int num = 10;
		ob.change(num);
		System.out.println("num : "+num);
	}
}

