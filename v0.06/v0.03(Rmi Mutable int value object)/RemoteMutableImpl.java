import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

// Implementation of the remote interface
public class RemoteMutableImpl extends UnicastRemoteObject implements RemoteMutable {
    private int value;

    public RemoteMutableImpl() throws RemoteException {
        super();
        this.value = 0; // Initial value
    }

    @Override
    public void setValue(int value) throws RemoteException {
        this.value = value;
    }

    @Override
    public int getValue() throws RemoteException {
        return this.value;
    }
}
