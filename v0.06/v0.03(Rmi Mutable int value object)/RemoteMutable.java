import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface
public interface RemoteMutable extends Remote {
    // Method to set a value
    void setValue(int value) throws RemoteException;
    
    // Method to get the value
    int getValue() throws RemoteException;
}
