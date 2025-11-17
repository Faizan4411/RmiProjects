// package frames;

import java.sql.*;
import java.util.*;
import java.util.Vector;
import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;
// import BeanClass.*;
import java.io.Serializable;

/**
 *
 * @author faizan hussain
 */
 
public class DBManagerImp implements DBManager{ 

	private Connection con;
	{
        try {
            init();
        } catch (Exception e) {
            System.out.println("Exception : "+e);
        }
    }

    private void init() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Connected Successfully..");
		// con=DriverManager.getConnection("jdbc:mysql://192.168.0.106:3306/usindh","root","");
		con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/usindh", "root", "");

		System.out.println("Connected SuccessFully........");
		
		
        // Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
		// con=DriverManager.getConnection("jdbc:ucanaccess://accessManager//accessManager.accdb");
		// System.out.println("Successfully connection with Database 1");
    }

    
    // private transient Connection con;
	// DBManagerImp(){
		// try{
			
			// Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			// con=DriverManager.getConnection("jdbc:ucanaccess://accessManager//accessManager.accdb");
			// System.out.println("Successfully connection with Database 1");   
		// }catch(Exception e){
			// e.printStackTrace();
		// }    
	// }
	
	public static void main(String [] args)throws Exception{
		// Create and export the remote object
        DBManager databaseManagerServer = new DBManagerImp();
        DBManager stub = (DBManager)UnicastRemoteObject.exportObject(databaseManagerServer, 0);
		Runtime.getRuntime().exec("rmiregistry 9999");
		//
		// Bind the remote object's stub in the registry
        Registry registry = LocateRegistry.createRegistry(9999);
        registry.rebind("faizan", stub);
        // Naming.rebind("faizan", stub);

        System.out.println("Server ready");
	}
	
    
    public Vector getFaculty()throws SQLException,RemoteException{// Vector getFaculty state
        String query="Select * from faculty";
        System.out.println(query);
       
        Statement st=null;
        ResultSet result=null; 
		Vector v=new Vector();
        try{
            st=con.createStatement();
            result=st.executeQuery(query);
			while(result.next()){// while state
               FacultyBean bean=new FacultyBean();
               
               bean.setFacId(result.getInt("fac_id"));
               bean.setFacName(result.getString("fac_name"));
               bean.setRemarks(result.getString("remarks"));
			 
               
               v.addElement(bean);
			}// close while
           return v;
        }finally{// finally state
            if(result!=null)result.close();
            if(st!=null)st.close();
        }// close finally Method
		// return v;
    }// close Vector getFaculty ...
    
    public Vector getDepartments(int facId)throws SQLException,RemoteException{// getDepartments state
        String query="select * from department where fac_id = "+facId;
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{// try statements state
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
            
            while(result.next()){ // while state
               DepartmentBean bean=new DepartmentBean();
               
               bean.setFacId(result.getInt("fac_id"));
               bean.setDeptId(result.getInt("dept_id"));
               bean.setDeptName(result.getString("dept_name"));
               bean.setRemarks(result.getString("remarks"));
            
                v.addElement(bean);
            }// close while
            return v;
        }finally{// finally statements state
            if(result!=null)result.close();
            if(st!=null)st.close();
        }// close finally statements
    }// close getDepartments 
    
    public Vector getProgram(int deptId)throws SQLException,RemoteException{// getProgram state
        String query="select * from program where dept_id = "+deptId;
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        try{// try statements state
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
            
            while(result.next()){ // while state
               ProgramBean bean=new ProgramBean();
               
               bean.setDeptId(result.getInt("dept_id"));
               bean.setProgId(result.getInt("prog_id"));
               bean.setProgName(result.getString("prog_name"));
               bean.setDurationInSem(result.getString("duration_in_sem"));
               bean.setRemarks(result.getString("remarks"));
              
                v.addElement(bean);
            }// close while
            return v;
        }finally{// finally statements state
            if(result!=null)result.close();
            if(st!=null)st.close();
        }// close finally statements
    }// close getProgram
    
    public Vector getBatch(int progId)throws SQLException,RemoteException{// getBatch state
        String query="select * from batch where prog_id = "+progId;
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        try{// try statements state
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
            
            while(result.next()){ // while state
               BatchBean bean=new BatchBean();
               
               bean.setProgId(result.getInt("prog_id"));
               bean.setBatchId(result.getInt("batch_id"));
               bean.setBatchYear(result.getString("batch_year"));
               bean.setShift(result.getString("shift"));
               bean.setGroupDesc(result.getString("group_desc"));
               bean.setRemarks(result.getString("remarks"));
                v.addElement(bean);
            }// close while
            return v;
        }finally{// finally statements state
            if(result!=null)result.close();
            if(st!=null)st.close();
        }// close finally statements
    }// close getBatch
    
    public Vector getStudent(int batchId)throws SQLException,RemoteException   {// getStudent state
        String query="select * from student where batch_id = "+batchId;
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        try{// try statements state
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
            
            while(result.next()){ // while state
               StudentBean bean=new StudentBean();
               
               bean.setBatchId(result.getInt("batch_id"));
               bean.setStdId(result.getInt("std_id"));
               bean.setStdName(result.getString("std_name"));
               bean.setFName(result.getString("fname"));
               bean.setSurName(result.getString("surname"));
               bean.setRollNo(result.getString("roll_no"));
               bean.setRemarks(result.getString("remarks")); 
                v.addElement(bean);
            }// close while
            return v;
        }finally{// finally statements state
            if(result!=null)result.close();
            if(st!=null)st.close();
        }// close finally statements
    }// close getStudent
   
    public int deleteFaculty (int facId)throws SQLException,RemoteException{// deleteFaculty state
        String query="delete from faculty where fac_id="+facId;
        System.out.println(query);
        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        }finally{// finally state
            if(st!=null)st.close();
        }// close finally 
    }// close deleteFaculty
    
    public int deleteDepartment(int deptId)throws SQLException,RemoteException{// deleteDepartments state
        String query="delete from department where dept_id="+deptId;
        System.out.println(query);
        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        }finally{// finally state
            if(st!=null)st.close();
        }// close finally 
    }// close deleteDepartments
    
    public int deleteProgram(int progId)throws SQLException,RemoteException{// deleteProgram state
        String query="delete from program where prog_id="+progId;
        System.out.println(query);
        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query); 
            return rows;
        }finally{// finally state
            if(st!=null)st.close();
        }// close finally 
    }// close deleteProgram 
    
    public int deleteBatch(int batchId)throws SQLException,RemoteException{// deleteBatch state
        String query="delete from batch where batch_id="+batchId;
        System.out.println(query);
        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        }finally{// finally state
            if(st!=null)st.close();
        }// close finally 
    }// close Batch
    
    public int deleteStudent(int stdId)throws SQLException,RemoteException{// deleteDepart state
        String query="delete from student where std_id="+stdId;
        System.out.println(query);
        Statement st=null;
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        }finally{// finally state
            if(st!=null)st.close();
        }// close finally 
    }
    
	public int updateFaculty(int facId, String facName,String remarks)throws SQLException,RemoteException{
		String query="update Faculty set fac_name = '"+facName+"',remarks='"+remarks+"' where fac_id= "+facId;
		System.out.println(query);
		Statement st=null;
		try{
			st=con.createStatement();
			int rows=st.executeUpdate(query);
			return rows;
		}finally{
			if(st!=null){
				st.close();
			}
		}
	   
	}
   
	public int updateDepartment(int deptId,String deptName,String remarks)throws SQLException,RemoteException{
   
       String query="update Department set dept_name = '"+deptName+"', remarks = '"+remarks+"' where dept_id= "+deptId;
       System.out.println(query);
       
       Statement st=null;
       
		try{   
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}finally{
           if(st!=null)st.close();
		}
	}
   
	public int updateProgram(int progId, String progName, String durationInSem, String Remarks)throws SQLException,RemoteException{
       String query="update program set prog_name= '"+progName+"', duration_in_sem= '"+durationInSem+"', remarks= '"+Remarks+"' where prog_id= "+progId;
       System.out.println(query);
       Statement st=null;
		try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}
		finally{
			if(st!=null)st.close();	
		}
	}
   
	public int updateBatch(int batchId, String batchYear,String Shift,String groupDesc,String remarks )throws SQLException,RemoteException{
       String query="update batch set batch_year= '"+batchYear+"', shift= '"+Shift+"', group_desc= '"+groupDesc+"', remarks= '"+remarks+"' where batch_id= "+batchId;
       System.out.println(query);
       Statement st=null;
		try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}finally{
			if(st!=null)st.close();
		}
   
	}
   
	public int updateStudent(int stdId,String stdName,String fName,String surName, String rollNo, String remarks)throws SQLException,RemoteException{
       String query="update student set std_name= '"+stdName+"', fname= '"+fName+"', surname= '"+surName+"', roll_no= '"+rollNo+"', remarks= '"+remarks+"' where std_id= "+stdId;
       System.out.println(query);
       Statement st=null;
		try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}finally{
           if(st!=null)st.close();
		}
	}
   
	public int addFaculty (String facName,String remarks)throws SQLException,RemoteException{
		String query="insert into faculty(fac_name,remarks)values('"+facName+"', '"+remarks+"')";
		System.out.println(query);
		Statement st=null;
		try{
			st=con.createStatement();
			int rows=st.executeUpdate(query);
			return rows;
		}finally{
			if(st!=null)st.close();
		}   
	}
   
	public int addDepartment(int facId, String deptName, String remarks)throws SQLException,RemoteException{
       String query="insert into department(fac_id, dept_name,remarks)values('"+facId+"', '"+deptName+"', '"+remarks+"')";
       System.out.println(query);
       Statement st=null;
       try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}
		finally{
           if(st!=null)st.close();

		}
	}
   
	public int addProgram(int deptId, String progName,String durationInSem, String Remarks)throws SQLException,RemoteException{
       String query="insert into program(dept_id, prog_name, duration_in_sem, remarks) values ('"+deptId+"', '"+progName+"', '"+durationInSem+"', '"+Remarks+"')";
       System.out.println(query);
       Statement st=null;
		try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}finally{
			if(st!=null)st.close();
		}    
	}
   
	public int addBatch(int progId, String batchYear, String shift, String groupDesc,String remarks)throws SQLException,RemoteException{
       String query="insert into batch(prog_id, batch_year, shift, group_desc, remarks) values ('"+progId+"', '"+batchYear+"', '"+shift+"', '"+groupDesc+"', '"+remarks+"')";
       System.out.println(query);
       Statement st=null;
		try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}finally{
			if(st!=null)st.close();
		}   
	}
   
	public int addStudent(int batchId, String stdName, String fName, String surName, String rollno, String Remarks)throws SQLException,RemoteException{
       String query="insert into student(Batch_id, Std_name, Fname, Surname, roll_no, Remarks) values ('"+batchId+"', '"+stdName+"', '"+fName+"', '"+surName+"', '"+rollno+"', '"+Remarks+"')";
       System.out.println(query);
       Statement st=null;
		try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
		}
		finally{ 
           if(st!=null)st.close();
		}
	}
   
    // public static void main(String arg[]){
        // DBManagerImp ob=new DBManagerImp();
    // }
}// DatabaseManager close
// public class MyVector extends Vector implements Serializable{}

