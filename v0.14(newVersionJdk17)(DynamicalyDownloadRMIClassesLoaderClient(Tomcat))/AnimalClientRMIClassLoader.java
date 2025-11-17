import java.net.URL;
import java.net.URLClassLoader;

public class AnimalClientRMIClassLoader {
    public static void main(String args[])throws Exception {
        try {
			URL classUrl=new URL("http://localhost:8080/");
			URL[] classUrls={classUrl};
			
			URLClassLoader urlClassLoader = new URLClassLoader(classUrls);
			
			Class<?> loadedClass= Class.forName("MainClass",true,urlClassLoader);
			
			System.out.println("Class loaded: "+loadedClass.getName());
			Object instance= loadedClass.getDeclaredConstructor().newInstance();
			
			urlClassLoader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}
