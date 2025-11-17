
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {

    public static void main(String arg[]) {
        try {
            ClassDownloadImpl classDownloadImpl = new ClassDownloadImpl();
            Registry registry = LocateRegistry.createRegistry(8899); 
            registry.rebind("ClassDownloadServer", classDownloadImpl);
            System.out.println("Server started...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
