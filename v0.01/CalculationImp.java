import java.rmi.*;
import java.rmi.server.*;
class CalculationImp implements Calculation{
	public int add(int a,int b)throws RemoteException{
		int result=a+b;
		
		return result;
	}
}