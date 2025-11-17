import java.rmi.server.RMIClassLoader;
import java.rmi.*;
import java.util.*;

public class DynamicPolicy {
    public static void main(String[] args) throws Exception {
		try{
        // Set the security policy file (assuming it's in the current directory)
        System.setProperty("java.security.policy", "faizan.policy");

        
		
		RMISecurityManager manager=new RMISecurityManager();
		
        System.setSecurityManager(manager);

        String url = "http://localhost:8080/";
        

		Scanner as=new Scanner(System.in);
		String fileName="Dog";
		
		// do{
			// System.out.print("Enter Class Name: ");
			// fileName=as.nextLine();
			
			Class<?> clazz = RMIClassLoader.loadClass(url, fileName);
			// clazz.getDeclaredConstructor().newInstance();
			Object obj = clazz.getDeclaredConstructor().newInstance();
			// if (obj instanceof Animal) {
				Animal animal = (Animal) obj;
				animal.sound();
				animal.legs();
				animal.eyes();
				
			// } else {
				// System.out.println("The class does not implement Animal interface.");
			// }
			
			
			// Class c=RMIClassLoader.loadClass("http://localhost:8080/",fileName);
			
			// Object ob=c.newInstance();
			
			// Animal a=(Animal)ob;
			
			// a.sound();
			// a.legs();
			// a.eyes();
			
			// System.out.println("Do you want Enter again y/n ");
			// fileName=as.nextLine();
			
			
		// }while(fileName.equals("Y") || fileName.equals("y"));

		} catch (InstantiationException e) {
			System.out.println("Error instantiating the class: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("An error occurred: " + e.getMessage());
		}
    }
}

//--------------------------------------------------------

// public class DynamicPolicy {
    // public static void main(String[] args) throws Exception {
       // // Set the security policy file (assuming it's in the current directory)
        // System.setProperty("java.security.policy", "faizan.policy");

       // //  Install a SecurityManager for proper security checks
        // System.setSecurityManager(new SecurityManager());

        // String url = "http://localhost:8080/";

        // // Load the remote class using RMIClassLoader
        // Class c = RMIClassLoader.loadClass(url, "Animal");

        // // Create an instance of the remote object
        // Object ob = c.newInstance();
        // Animal a = (Animal) ob;

        // // Invoke methods on the remote object
        // a.sound();
        // a.eyes();
        // a.legs();
    // }
// }




//----------------------------------------------------
// import java.rmi.RMISecurityManager;
// import java.rmi.server.RMIClassLoader;
// class DynamicPolicy{
	// public static void main(String arg[])throws Exception{
		// System.setProperty("java.security.policy","faizan.policy");
		// String s=System.getProperty("java.security.policy");
		// RMISecurityManager manager=new RMISecurityManager();
		
		// System.setSecurityManager(manager);
		
		// String url="http:\\localhost:8080\\";
		
		// Class c=RMIClassLoader.loadClass(url,"Animal");
		// Object ob=c.newInstance();
		// Animal a=(Animal)ob;
		// a.sound();
		// a.eyes();
		// a.legs();
	// }
// }
