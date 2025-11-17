import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class RemoteMutableServer {
    public static void main(String[] args) {
        try {
            // Create an instance of the remote object
            RemoteMutableImpl obj = new RemoteMutableImpl();

            // Create registry and bind the object
            LocateRegistry.createRegistry(1199); // Default port
            Naming.rebind("//localhost/RemoteMutable", obj);

            System.out.println("Server is running...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
