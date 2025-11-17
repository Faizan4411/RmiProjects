import java.io.FileOutputStream;
import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class Client {

    public static void main(String[] args) {
		Scanner as=new Scanner(System.in);
        try {
            // Registry registry = LocateRegistry.getRegistry("localhost", 8899);
            // Registry registry = LocateRegistry.getRegistry("rmi//192.168.0.101", 8899);
			Registry registry = LocateRegistry.getRegistry("192.168.0.103", 8899);
            ClassDownload classDownload = (ClassDownload) registry.lookup("ClassDownloadServer");
            char yess;
			do{
			System.out.print("Enter Class Loading Name: ");
            String className =as.next();
            
           
            byte[] classBytes = classDownload.downloadClassFile(className);
            
           
            saveClassFile(className, classBytes);
            
            System.out.println("Class file downloaded successfully!");
			System.out.print("Do you want Enter Again y/n: ");
			yess=as.next().charAt(0);
			
			}while(yess=='Y' || yess=='y');
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }

    private static void saveClassFile(String className, byte[] classBytes) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(className + ".class")) {
            fos.write(classBytes);
        }
    }
}
