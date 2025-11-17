import java.rmi.*;
import java.rmi.server.*;

public class RmiServer{
	public static void main(String arg[])throws Exception{
		
		CalculationImp ob=new CalculationImp();
		
		Naming.rebind("rmi://localhost/:1099/ali",ob);
		
	}
}