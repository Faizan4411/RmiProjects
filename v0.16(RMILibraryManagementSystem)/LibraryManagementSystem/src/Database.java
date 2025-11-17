
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 *
 * @author Faizan Hussain
 */
public class Database {
    public static DatabaseInterface database()throws RemoteException,Exception{
     
        Registry registry=LocateRegistry.getRegistry("localhost",9999);
        
        DatabaseInterface dbServer=(DatabaseInterface)registry.lookup("faizan");
        return dbServer;
    }
}
