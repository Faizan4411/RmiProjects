import java.sql.*;
import java.util.*;

/**
 *
 * @author faizan hussain
 */
public class DatabaseManager { // DatabaseManager state
    
    private static Connection con;
    
    static{
    
    
        try{
            
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        
            con=DriverManager.getConnection("jdbc:ucanaccess://C:\\xampp\\htdocs/accessManager.accdb");
        
            System.out.println("Successfully connection with Database 1");   
        }
        catch(Exception e){
            e.printStackTrace();
        }    
    }
    
    //private init()throws Exception{// init state  
       
    //}// init close
    
    public static Vector getFaculty()throws Exception{// Vector getFaculty state
    
        String query="Select * from faculty";
        
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{
            st=con.createStatement();
            result=st.executeQuery(query);
            Vector v=new Vector();
           
           while(result.next()){// while state
               FacultyBean bean=new FacultyBean();
               
               bean.setFacId(result.getInt((1)));
               bean.setFacName(result.getString("fac_name"));
               bean.setRemarks(result.getString("remarks"));
               
               v.addElement(bean);
           }// close while
           return v;
        }finally{// finally state
            if(result!=null){
                result.close();
            }
            if(st!=null)
                st.close();
        }// close finally Method
    }// close Vector getFaculty ...
    
    public static Vector getDepartments(int facId)throws Exception{// getDepartments state
    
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
        }// close try statements
        finally{// finally statements state
            if(result!=null){
                result.close();
            }
            if(st!=null){
                st.close();
            }
        
        
        }// close finally statements
    }// close getDepartments 
    
    public static Vector getProgram(int deptId)throws Exception{// getProgram state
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
        }// close try statements
        finally{// finally statements state
            if(result!=null){
                result.close();
            }
            
             if(st!=null)
                st.close();
        
        
        }// close finally statements
    }// close getProgram
    
    public static Vector getBatch(int progId)throws Exception{// getBatch state
    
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
        }// close try statements
        
        finally{// finally statements state
        
            if(result!=null){
            
                result.close();
            }
            
             if(st!=null)
                st.close();
        
        
        }// close finally statements
    }// close getBatch
    
    public static Vector getStudent(int batchId)throws Exception   {// getStudent state
    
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
        }// close try statements
        
        finally{// finally statements state
        
            if(result!=null){
            
                result.close();
            }
            
             if(st!=null)
                st.close();
        
        
        }// close finally statements
    }// close getStudent
        
    public static int deleteFaculty (int facId)throws Exception{// deleteFaculty state
    
        String query="delete from faculty where fac_id="+facId;
    
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
        }
        finally{// finally state
        
            if(st!=null){
            
                st.close();
            }
        
        }// close finally 
        
    }// close deleteFaculty
    
    public static int deleteDepartment(int deptId)throws Exception{// deleteDepartments state
    
        String query="delete from department where dept_id="+deptId;
    
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
        }
        finally{// finally state
        
            if(st!=null){
            
                st.close();
            }
        
        }// close finally 
        
    }// close deleteDepartments
    
    public static int deleteProgram(int progId)throws Exception{// deleteProgram state
    
        String query="delete from program where prog_id="+progId;
    
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
        }
        finally{// finally state
        
            if(st!=null){
            
                st.close();
            }
        
        }// close finally 
        
    }// close deleteProgram 
    
    public static int deleteBatch(int batchId)throws Exception{// deleteBatch state
    
        String query="delete from batch where batch_id="+batchId;
    
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
        }
        finally{// finally state
        
            if(st!=null){
            
                st.close();
            }
        
        }// close finally 
        
    }// close Batch
    
    public static int deleteStudent(int stdId)throws Exception{// deleteDepart state
    
        String query="delete from student where std_id="+stdId;
    
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
        }
        finally{// finally state
        
            if(st!=null){
            
                st.close();
            }
        
        }// close finally 
        
    }
    
public static int updateFaculty(int facId, String facName,String remarks)throws Exception{
   
    String query="update Faculty set fac_name = '"+facName+"',remarks='"+remarks+"' where fac_id= "+facId;
    System.out.println(query);
    Statement st=null;
    try{
        st=con.createStatement();
        int rows=st.executeUpdate(query);
        return rows;
    }
    finally{
        if(st!=null){
            st.close();
        }
    }
   
}
   
   public static int updateDepartment(int deptId,String deptName,String remarks)throws Exception{
   
       String query="update Department set dept_name = '"+deptName+"', remarks = '"+remarks+"' where dept_id= "+deptId;
       
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
   }
   
   public static int updateProgram(int progId, String progName, String durationInSem, String Remarks)throws Exception{
   
       String query="update program set prog_name= '"+progName+"', duration_in_sem= '"+durationInSem+"', remarks= '"+Remarks+"' where prog_id= "+progId;
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
   }
   
   public static int updateBatch(int batchId, String batchYear,String Shift,String groupDesc,String remarks )throws Exception{
   
       String query="update batch set batch_year= '"+batchYear+"', shift= '"+Shift+"', group_desc= '"+groupDesc+"', remarks= '"+remarks+"' where batch_id= "+batchId;
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
   
   }
   
   public static int updateStudent(int stdId,String stdName,String fName,String surName, String rollNo, String remarks)throws Exception{
   
       String query="update student set std_name= '"+stdName+"', fname= '"+fName+"', surname= '"+surName+"', roll_no= '"+rollNo+"', remarks= '"+remarks+"' where std_id= "+stdId;
       
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
   }
   
public static int addFaculty(String facName,String remarks)throws Exception{
    String query="insert into faculty(fac_name,remarks)values('"+facName+"', '"+remarks+"')";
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
   
   public static int addDepartment(int facId, String deptName, String remarks)throws Exception{
   
       String query="insert into department(fac_id, dept_name,remarks)values('"+facId+"', '"+deptName+"', '"+remarks+"')";
       System.out.println(query);
       
       Statement st=null;
       try{
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
           if(st!=null)        
            st.close();
           
       }
   }
   
   public static int addProgram(int deptId, String progName,String durationInSem, String Remarks)throws Exception{
   
       String query="insert into program(dept_id, prog_name, duration_in_sem, remarks) values ('"+deptId+"', '"+progName+"', '"+durationInSem+"', '"+Remarks+"')";
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
           
   }
   
      public static int addBatch(int progId, String batchYear, String shift, String groupDesc,String remarks)throws Exception{
   
       String query="insert into batch(prog_id, batch_year, shift, group_desc, remarks) values ('"+progId+"', '"+batchYear+"', '"+shift+"', '"+groupDesc+"', '"+remarks+"')";
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
           
   }
   
        public static int addStudent(int batchId, String stdName, String fName, String surName, String rollno, String Remarks)throws Exception{
   
       String query="insert into student(Batch_id, Std_name, Fname, Surname, roll_no, Remarks) values ('"+batchId+"', '"+stdName+"', '"+fName+"', '"+surName+"', '"+rollno+"', '"+Remarks+"')";
       System.out.println(query);
       
       Statement st=null;
       
       try{
       
           st=con.createStatement();
           int rows=st.executeUpdate(query);
           return rows;
       }
       finally{
       
           if(st!=null){
           
               st.close();
           }
       }
           
   }
   
    
    public static void main(String arg[]){
    
        DatabaseManager ob=new DatabaseManager();
    
    
    }
   

   
   
  
}// DatabaseManager close


