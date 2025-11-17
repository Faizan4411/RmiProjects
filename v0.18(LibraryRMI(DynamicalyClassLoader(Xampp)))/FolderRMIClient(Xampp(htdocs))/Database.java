
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 *
 * @author Faizan Hussain
 */
public class Database {
    public static DatabaseInterface database()throws RemoteException,Exception{
     
       // Registry registry=LocateRegistry.getRegistry("192.168.0.106",9999);
	   Registry registry=LocateRegistry.getRegistry("192.168.18.53",9999);
        
        DatabaseInterface dbServer=(DatabaseInterface)registry.lookup("faizan");
        return dbServer;
    }
}
