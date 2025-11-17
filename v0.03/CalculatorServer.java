import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create and export the remote object
            CalculatorInterface calculator = new CalculatorImpl();

            // Create the registry and bind the remote object's reference in it
            LocateRegistry.createRegistry(1099);
            Naming.bind("CalculatorService", calculator);

            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}