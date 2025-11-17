import java.rmi.server.RMIClassLoader;
import java.net.MalformedURLException;

public class AnimalClientRMIClassLoader {
    public static void main(String[] args)throws Exception {
		System.setProperty("java.security.policy", "faizan.policy");

      
            System.setSecurityManager(new SecurityManager());
      
		
        try {
            String codebase = "http://localhost/";
            String className = "Abc";

            Class<?> loadedClass = RMIClassLoader.loadClass(codebase, className);

			loadedClass.newInstance();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.out.println("Failed to load class.");
            e.printStackTrace();
        } 
    }
}
