import java.rmi.server.RMIClassLoader;

public class LibraryRMIClassLoader {
	public static void main(String arg[])throws Exception{
		
		System.setProperty("java.security.policy","faizan.policy");
		System.setSecurityManager(new SecurityManager());
		
		// String codebase="http://192.168.0.106/";
		String codebase="http://192.168.18.53/";
		// String codebase="http://localhost/";
		String className="MainFrame";
		
		Class<?> loadedClass=RMIClassLoader.loadClass(codebase,className);
		
		loadedClass.newInstance();
		
	}
}