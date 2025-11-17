import java.rmi.*;
import java.rmi.server.*;

interface Calculation extends Remote{
	int add(int a, int b)throws RemoteException;
}

