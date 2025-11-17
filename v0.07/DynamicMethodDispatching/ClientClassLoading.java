import java.rmi.server.RMIClassLoader;
import java.rmi.*;

class ClientClassLoading{
	public static void main(String arg[]){
		 try{
			Class c=RMIClassLoader.loadClass("http://localhost:8080/","Dog");
            //Class c=Class.forName("Dog");
            Object ob=c.newInstance();
            
            AnimalInterface a=(AnimalInterface)ob;
            
            a.sound();
            a.eyes();
            a.legs();
           
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }catch(Exception ex){
            ex.printStackTrace();
        }
	}
}