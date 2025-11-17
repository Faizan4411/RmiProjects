import java.io.Serializable;
import java.rmi.*;
import java.rmi.server.*;
import java.net.MalformedURLException;


class TestRef implements Ref{
    
    public void change(Box ob)throws RemoteException{
        ob.feet+=5;
        ob.inch+=5;
		
    }
	
	public void change(int num)throws RemoteException{
		num+=5;
	}
}



public class RmiServer{
	public static void main(String arg[]) throws RemoteException, MalformedURLException{
		TestRef ob=new TestRef();
		
		UnicastRemoteObject.exportObject(ob);
		Naming.rebind("ali", ob);
		System.out.println("Rmi Server started..");
	}
}