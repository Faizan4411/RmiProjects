import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.net.MalformedURLException;

class RmiServer {
    public static void main(String args[]) {
        try {
            AnimalInterface ob = new Animal();
            int port = 1099; // RMI default port

            UnicastRemoteObject.exportObject(ob, port);

            Naming.rebind("ali", ob);
            System.out.println("RMI server started...");
        } catch (RemoteException | MalformedURLException e) {
            e.printStackTrace();
        }
    }
}













// import java.rmi.server.*;
// import java.rmi.*;

// class RmiServer{
	// public static void main(String art[])throws Exception{
		// AnimalInterface ob = new Animal();
		
		// UnicastRemoteObject.exportObject(ob,9999);
		
		// Naming.rebind("ali",ob);
		// System.out.println("Rmi server started...");
	// }
// }