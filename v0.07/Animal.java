import java.rmi.RemoteException;
public class Animal implements AnimalInterface{
	public void sound()throws RemoteException{
		System.out.println("Sound ");
	}
	public void legs()throws RemoteException{
		System.out.println("Four Legs ");
	}
	public void eyes()throws RemoteException{
		System.out.println("Two Eyes ");
	}
}

class Cat extends Animal{
	public void sound()throws RemoteException{ // override
		System.out.println("Miyaoon Miyaoon mm....");
	}
}

class Dog extends Animal{
	public void sound()throws RemoteException{// override
		System.out.println("Wawoo ww woo woo ");
	}
}

class Human extends Animal{
	public void sound()throws RemoteException{// override
		System.out.println("Spoken language..");
	}
	public void legs()throws RemoteException{
		System.out.println("Two Legs");
	}
}