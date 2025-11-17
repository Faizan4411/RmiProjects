import java.rmi.*;
import java.sql.*;
import java.util.*;

public interface DatabaseInterface extends Remote{
	
	public Vector getFaculty()throws SQLException,RemoteException;
	public Vector getDepartments(int facId)throws SQLException,RemoteException;
	public Vector getProgram(int deptId)throws SQLException,RemoteException;
	public Vector getBatch(int progId)throws SQLException,RemoteException;
	public Vector getStudent(int batchId)throws SQLException,RemoteException;
	public Vector getBooks(int deptId)throws SQLException,RemoteException;
	public Vector getBookIssue(int bookId)throws SQLException,RemoteException;
	public int deleteFaculty (int facId)throws SQLException,RemoteException;
	public int deleteDepartment(int deptId)throws SQLException,RemoteException;
	public int deleteProgram(int progId)throws SQLException,RemoteException;
	public int deleteBatch(int batchId)throws SQLException,RemoteException;
	public int deleteStudent(int stdId)throws SQLException,RemoteException;
	public int deleteBooks(int bookId)throws SQLException,RemoteException;
	public int deleteBookIssued(int BookIssued)throws SQLException,RemoteException;
	public int updateFaculty(int facId, String facName,String remarks)throws SQLException,RemoteException;
	public int updateDepartment(int deptId,String deptName,String remarks)throws SQLException,RemoteException;
	public int updateProgram(int progId, String progName, String durationInSem, String Remarks)throws SQLException,RemoteException;
	public int updateBatch(int batchId, String batchYear,String Shift,String groupDesc,String remarks )throws SQLException,RemoteException;
	public int updateStudent(int stdId,String stdName,String fName,String surName, String rollNo, String remarks)throws SQLException,RemoteException;
	public int updateBooks(int bookId, String bookName, String authorEditor, String volumeEdition, int quantity, int price,String purchaseFrom,String dateOfPurchase,int isbNo,int accessNo,String yearOfPublish,int numberOfPage,String publisherName , String remarks )throws SQLException,RemoteException;
	public int updateBookIssue(int booksIssued,String dateOfIssued,String dateOfReturn,int fine, String remarks )throws SQLException,RemoteException;
	public int addFaculty(String facName,String remarks)throws SQLException,RemoteException;
	public int addDepartment(int facId, String deptName, String remarks)throws SQLException,RemoteException;
	public int addProgram(int deptId, String progName,String durationInSem, String Remarks)throws SQLException,RemoteException;
	public int addBatch(int progId, String batchYear, String shift, String groupDesc,String remarks)throws SQLException,RemoteException;
	public int addStudent(int batchId, String stdName, String fName, String surName, String rollno, String Remarks)throws SQLException,RemoteException;
	public int addBooks(int deptId, String bookName, String authorEditor, String volumeEdition, int quantity, int price, String purchaseFrom, String dateOfPurchase, int isbNO,int accessNo, String yearOfPublish, int numberOfPage, String publisherName,String remarks )throws SQLException,RemoteException;
	public int addBookIssue(int bookId,int stdId,String dateOfIssued,String dateOfReturn,int fine,String remarks)throws SQLException,RemoteException;
	public Vector getDefaulters()throws SQLException,RemoteException;
	
}