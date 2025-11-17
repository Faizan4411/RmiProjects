import java.rmi.*;
import java.rmi.server.*;

public interface Calculation extends Remote{
	int add(int a, int b)throws RemoteException;
}

public class CalculationImp extends UnicastRemoteObject implements Calculation{
	public CalculationImp()throws RemoteException{
		super();
		System.out.println("server started/export object  ");
	} 

	public int add(int a,int b)throws RemoteException{
		System.out.println("Iam add()...");
		return a+b;
	}
}