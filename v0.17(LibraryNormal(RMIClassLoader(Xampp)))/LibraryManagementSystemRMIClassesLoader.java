import java.rmi.server.RMIClassLoader;

public class LibraryManagementSystemRMIClassesLoader{
	public static void main(String arg[])throws Exception{
		System.setProperty("java.security.policy","faizan.policy");
		System.setSecurityManager(new SecurityManager());
		
		String codebase="http://localhost/";
		String className="MainFrame";
		
		Class<?> loadedClass= RMIClassLoader.loadClass(codebase,className);
		
		loadedClass.newInstance();
	}
}