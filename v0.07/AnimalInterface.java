import java.rmi.Remote;
import java.rmi.RemoteException;

public interface AnimalInterface extends Remote{
	void sound()throws RemoteException ;
	void legs()throws RemoteException;
	void eyes()throws RemoteException;
	
}