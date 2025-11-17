import java.rmi.server.RMIClassLoader;

public class TicTacTeoRMIClassLoader{
	public static void main(String arg[])throws Exception{
		System.setProperty("java.security.policy","faizan.policy");
		System.setSecurityManager(new SecurityManager());
		
		// String codebase="http://192.168.0.106/";
		// String codebase="http://192.168.0.101/";
		String codebase="http://192.168.18.53/";
		String className="ClientTictacteo";
		
		Class<?> loadedClass=RMIClassLoader.loadClass(codebase,className);
		Object instance = loadedClass.newInstance();
        
     //   loadedClass.getMethod("disableButtons").invoke(instance);
		 loadedClass.getMethod("main").invoke(instance);
		//loadedClass.newInstance();
		
	}
}