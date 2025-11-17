/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */




import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;

/**
 *
 * @author Ntech
 */
public class Defaulter {
    
    
 public static void show(){
   
    JFrame win=new JFrame("Books Defaulters...");
    
    Container con=win.getContentPane();
    
    con.setLayout(new BorderLayout(20,20));
    
    
    Toolkit kit=win.getToolkit();
    
    Dimension d=kit.getScreenSize();
    
    win.setBounds(0,0,d.width,d.height);
         
    Vector colVector=new Vector();
    Vector rowVector=new Vector();
    
    colVector.addElement("NAME");
    colVector.addElement("FATHER'S NAME");
    colVector.addElement("SURNAME");
    colVector.addElement("ROLL NO.");
    colVector.addElement("DATE OF ISSUED");
    colVector.addElement("DATE OF RETURN");
                    
    
 
        try{
            
        
             rowVector=Database.database().getDefaulters();
            
           
        
        }catch(Exception e){JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); e.printStackTrace();}

    
     JTable table=new  JTable(rowVector,colVector);
     JScrollPane scroll=new JScrollPane(table);
     con.add(scroll, BorderLayout.CENTER);
    
    win.show();  
   }//end method
}//end class
