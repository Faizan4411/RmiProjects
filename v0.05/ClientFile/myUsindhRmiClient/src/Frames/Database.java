/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frames;


//import databaseManagerTwo.DBManager;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
/**
 *
 * @author Faizan Hussain
 */
public class Database { // client   
    public static DBManager database()throws RemoteException, Exception {
//        Registry registry = LocateRegistry.getRegistry("192.168.18.53", 1099);        
//        Registry registry = LocateRegistry.getRegistry("localhost", 9999);        
         Registry registry = LocateRegistry.getRegistry("localhost", 9999);   
       //  System.out.println("Connection successFully Connected...");
        DBManager dbServer = (DBManager)registry.lookup("faizan");
        return dbServer;
    }
}