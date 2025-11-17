import java.rmi.Naming;

public class RemoteMutableClient {
    public static void main(String[] args) {
        try {
            // Lookup the remote object
            RemoteMutable obj = (RemoteMutable) Naming.lookup("//localhost/RemoteMutable");

            // Output the initial value
            System.out.println("Initial value: " + obj.getValue());

            // Modify the value
            obj.setValue(10);

            // Output the modified value
            System.out.println("Modified value: " + obj.getValue());
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
