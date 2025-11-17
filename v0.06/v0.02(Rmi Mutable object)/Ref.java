
import java.rmi.*;
public interface Ref extends Remote{
    public void change(Box ob)throws RemoteException;
	public void change(int num)throws RemoteException;
}