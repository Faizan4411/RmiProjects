import java.io.FileOutputStream;
import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;
import java.rmi.server.RMIClassLoader;
import java.rmi.*;

public class Client {

    public static void main(String[] args) {
		String className="";
		reversCallecdMethod(className);
    }
	
	public static void reversCallecdMethod(String className){
			String repeatName=className;
			
			
			System.setProperty("java.security.policy", "faizan.policy");
			RMISecurityManager manager=new RMISecurityManager();
			System.setSecurityManager(manager);
			
			Scanner as=new Scanner(System.in);
			try {
				// Registry registry = LocateRegistry.getRegistry("localhost", 8899);
				// Registry registry = LocateRegistry.getRegistry("rmi//192.168.0.101", 8899);
				// Registry registry = LocateRegistry.getRegistry("192.168.18.53", 8899);
				Registry registry = LocateRegistry.getRegistry("192.168.18.53", 8899);
				ClassDownload classDownload = (ClassDownload) registry.lookup("ClassDownloadServer");
				char yess;
				do{
					//if(className==null){
						System.out.print("Enter Class Loading Name: ");
						String name=as.next();
						className=name;
				//	}
					repeatName=className;
				
				
				
			   
				byte[] classBytes = classDownload.downloadClassFile(className);
				
				try{
					saveClassFile(className, classBytes);
				}catch(NoClassDefFoundError ex){
					
					
					System.out.println("Faizan error Testing: "+ex.toString());
					StringTokenizer token=new StringTokenizer(ex.toString(),":");
					token.nextToken();
					
					try{
						saveClassFile(token.nextToken(), classBytes);
					}catch(NoClassDefFoundError eex){
						reversCallecdMethod(repeatName);
					}
				}
				System.out.println("Class file downloaded successfully!");
				System.out.print("Do you want Enter Again y/n: ");
				yess=as.next().charAt(0);
				
				}while(yess=='Y' || yess=='y');
			} catch (Exception e) {
			   // System.err.println("Client exception: " + e.toString());
			   // e.printStackTrace();
			}
			
		}// End repeatMethod
	

    private static void saveClassFile(String className, byte[] classBytes) throws IOException,Exception {
        try (FileOutputStream fos = new FileOutputStream(className + ".class")) {
            fos.write(classBytes);
        }
		// if(!(className.equals("ClassDownload") || className.equals("ClassDownloadImpl_Stub"))){
			TestClassLoader(className);
		// }
    }
	
	static void TestClassLoader(String className)throws Exception{
		
		String url="http://192.168.18.53/";
		
		Class c=RMIClassLoader.loadClass(url,className);
	
		c.newInstance();
		// Object ob=c.newInstance();
		
		// Animal a=(Animal)ob;
		// a.sound();
		// a.eyes();
		// a.legs();
		
		
	}
	
}
