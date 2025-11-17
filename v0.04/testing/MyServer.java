import java.rmi.Naming;

public class MyServer {
    public static void main(String[] args) {
        try {
            MyRemoteInterface remoteObject = new MyRemoteImpl();
		
            Naming.rebind("MyRemoteObject", remoteObject);
            System.out.println("Server is ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
