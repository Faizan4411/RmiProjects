import java.rmi.*;
public class Client {
	public static void main(String args[]) {
		try{
			AddServerInterface st = (AddServerInterface)Naming.lookup("rmi://localhost/AddService");
			System.out.println(st.sum(30,8));
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
}