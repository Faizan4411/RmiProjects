import java.rmi.Naming;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Look up the remote object's reference
            CalculatorInterface calculator = (CalculatorInterface) Naming.lookup("rmi://localhost/CalculatorService");
           // CalculatorInterface calculator = (CalculatorInterface) Naming.lookup("rmi://192.168.18.55:1099/CalculatorService");

            // Invoke remote method
            // int result = calculator.add(5, 3);

            // System.out.println("Result from remote method: " + result);
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}