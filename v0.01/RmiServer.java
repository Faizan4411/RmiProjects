





import java.rmi.*;
import java.rmi.server.*;
class RmiServer{
	public static void main(String arg[])throws Exception{
		
		CalculationImp ob=new CalculationImp();
		
		UnicastRemoteObject.exportObject(ob);
		
		Naming.rebind("ali",ob);
		
		System.out.println("Rmi Server started...");
	}
} 