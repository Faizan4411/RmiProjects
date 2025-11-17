import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ClassDownload extends Remote {
    byte[] downloadClassFile(String className) throws RemoteException;
}