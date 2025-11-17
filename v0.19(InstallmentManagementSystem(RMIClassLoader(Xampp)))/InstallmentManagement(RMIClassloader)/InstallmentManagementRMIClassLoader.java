import java.rmi.server.RMIClassLoader;

public class InstallmentManagementRMIClassLoader{
	public static void main(String arg[])throws Exception{
		System.setProperty("java.security.policy","faizan.policy");
		System.setSecurityManager(new SecurityManager());
		
		// String codebase="http://192.168.0.106/";
		String codebase="http://192.168.0.101/";
		String className="MainFrame";
		
		Class<?> loadedClass=RMIClassLoader.loadClass(codebase,className);
		loadedClass.newInstance();
	}
}