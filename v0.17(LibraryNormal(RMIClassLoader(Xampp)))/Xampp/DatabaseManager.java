import java.sql.*;
import java.util.*;
import javax.swing.*;
/**
 *
 * @author Faizan Hussain
 */
public class DatabaseManager { // DatabaseManager state
    private static Connection con;    
    static{
        try{
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");  
            String file="C:\\xampp\\htdocs\\accessManager\\Library.accdb";
            con=DriverManager.getConnection("jdbc:ucanaccess://"+file);
            System.out.println("Successfully connection with Database 1");
        }
        catch(Exception e){
           JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); 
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
    
    public static Vector getProgram(int deptId)throws Exception{// getDepartments state
    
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
    }// close getDepartments
    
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
    
    public static Vector getBooks(int deptId)throws Exception{
    
        String query="select * from Books where dept_id = "+deptId;
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{
        
            st=con.createStatement();
            result=st.executeQuery(query);
            
            Vector v=new Vector();
            
            while(result.next()){
            
                BooksBean bean=new BooksBean();
                
                bean.setDeptId(result.getInt("dept_id"));
                bean.setBookId(result.getInt("book_id"));
                bean.setBookName(result.getString("book_name"));
                bean.setAuthorEditor(result.getString("author_editor"));
                bean.setVolumeEditor(result.getString("volume_edition"));
                bean.setQuantity(result.getInt("quantity"));
                bean.setPrice(result.getInt("price"));
                
                bean.setPurchaseFrom(result.getString("purchase_from"));
                bean.setDateOfPurchase(result.getString("date_of_purchase"));
                
                bean.setIsbNO(result.getInt("isb_no"));
                
                bean.setAccessNo(result.getInt("access_no"));
                bean.setYearOfPublish(result.getString("year_of_publish"));
                bean.setNumberOfPage(result.getInt("number_of_page"));
                bean.setPublisherName(result.getString("publisher_name"));
                bean.setRemarks(result.getString("remarks"));
                
                v.addElement(bean);
            
            }
            return v;
        }
            
        finally{
                    
            if(result!=null){result.close();}
            if(st!=null){ st.close();}
                    
        }
    }
    
    

    public static Vector getBookIssue(int bookId)throws Exception{
    
        String query="select * from  booksIssued where book_id = "+bookId;
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{
        
            st=con.createStatement();
            result=st.executeQuery(query);
            
            Vector v=new Vector();
            
            while(result.next()){
                
                BookIssueBean bean=new BookIssueBean();
                
                bean.setBookIssueId(result.getInt("book_issue_id"));
                bean.setBookId(result.getInt("book_id"));
                bean.setStdId(result.getInt("std_id"));
                bean.setDateOfIssued(result.getDate("date_of_issued"));
                bean.setDateOfReturn(result.getString("date_of_return"));
                bean.setFine(result.getInt("fine"));
                bean.setRemarks(result.getString("remarks"));
                v.addElement(bean);
            }
            return v;
        }
        finally{           
            if(result!=null){result.close();}
            if(st!=null){ st.close();}    
        }
    }
      
      

    
        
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
    
       public static int deleteBooks(int bookId)throws Exception{// deleteBooks state
    
        String query="delete from books where book_id="+bookId;
    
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
        
    }// close deleteBook 
       
       
        public static int deleteBookIssued(int BookIssued)throws Exception{// deleteDepart state
    
        String query="delete from BooksIssued where book_issue_id="+BookIssued;
    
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
   
     public static int updateBooks(int bookId, String bookName, String authorEditor, String volumeEdition, int quantity, int price,String purchaseFrom,String dateOfPurchase,int isbNo,int accessNo,String yearOfPublish,int numberOfPage,String publisherName , String remarks )throws Exception{
   
       String query="update Books set  book_name = '"+bookName+"', author_editor= '"+authorEditor+"', volume_edition='"+volumeEdition+"', quantity = "+quantity+", price="+price+", purchase_from='"+purchaseFrom+"', date_of_purchase='"+dateOfPurchase+"', isb_no="+isbNo+", access_no="+accessNo+", year_of_publish='"+yearOfPublish+"', number_of_page="+numberOfPage+", publisher_name='"+publisherName+"', remarks='"+remarks+"' where  book_id="+bookId;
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
     
      public static int updateBookIssue(int booksIssued,String dateOfIssued,String dateOfReturn,int fine, String remarks )throws Exception{
   
       String query="update booksIssued set  date_of_issued='"+dateOfIssued+"', date_of_return='"+dateOfReturn+"', fine="+fine+", remarks='"+remarks+"' where book_issue_id="+booksIssued;
       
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
       
           if(st!=null){
           
               st.close();
           }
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
        
        public static int addBooks(int deptId, String bookName, String authorEditor, String volumeEdition, int quantity, int price, String purchaseFrom, String dateOfPurchase, int isbNO,int accessNo, String yearOfPublish, int numberOfPage, String publisherName,String remarks )throws Exception{
        
            String query="insert into Books(dept_id, book_name, author_editor, volume_edition, quantity, price, purchase_from, date_of_purchase, isb_no, access_no, year_of_publish, number_of_page, publisher_name, remarks) values ('"+deptId+"', '"+bookName+"', '"+authorEditor+"', '"+volumeEdition+"', '"+quantity+"', '"+price+"', '"+purchaseFrom+"', '"+dateOfPurchase+"', '"+isbNO+"', '"+accessNo+"', '"+yearOfPublish+"', '"+numberOfPage+"', '"+publisherName+"', '"+remarks+"')";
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
        
        public static int addBookIssue(int bookId,int stdId,String dateOfIssued,String dateOfReturn,int fine,String remarks)throws Exception{
            String query="insert into BooksIssued (book_id, std_id, date_of_issued, date_of_return,fine, remarks)  values ("+bookId+", "+stdId+", '"+dateOfIssued+"', '"+dateOfReturn+"', "+fine+", '"+remarks+"')";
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
    }//end method
 
        public static Vector getDefaulters()throws Exception{
        
            String query="SELECT std_name,fname,surname,roll_no,date_of_issued,date_of_return FROM student"
                    + " ,Books,BooksIssued where date_of_issued>='2-apr-2000' and date_of_issued<='25-apr-2022' and date_of_return is null";
            System.out.println(query);
            
            Statement st=null;
            ResultSet result=null;
            
            try{
            
                st=con.createStatement();
                result=st.executeQuery(query);
                
                Vector rowsVector=new Vector();
                
                for( ; result.next();){
                
                    java.util.Date dateOfIssue=result.getDate("date_of_issued");
                    java.text.SimpleDateFormat f=new java.text.SimpleDateFormat("dd-MM-yyyy");
                    String dateOfIssueStr=f.format(dateOfIssue);
                    
                    Vector r=new Vector();
                    
                  

                    
                    r.addElement(result.getString("std_name"));
                    r.addElement(result.getString("fname"));
                    r.addElement(result.getString("surname"));
                    r.addElement(result.getString("roll_no"));
                    r.addElement(dateOfIssueStr);
                    r.addElement(result.getString("date_of_return"));
                    
                    rowsVector.addElement(r);
                }
                return rowsVector;
            
            }finally{
            
                if(result!=null)result.close();
                if(st!=null)st.close();
            
            }
        
        
        }
   
    
    
    public static void main(String ar[]){// Main Method state
    
        DatabaseManager ob=new DatabaseManager();
        
        
    
    }// close Main Method 

   
   
  
}// DatabaseManager close


