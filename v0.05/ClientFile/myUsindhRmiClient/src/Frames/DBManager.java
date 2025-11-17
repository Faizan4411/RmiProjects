package frames;
import java.rmi.*;
import java.util.*;
import java.sql.*;
public interface DBManager extends Remote{
	
    public Vector getFaculty()throws SQLException,RemoteException;
    public Vector getDepartments(int facId)throws SQLException,RemoteException;
    public Vector getProgram(int deptId)throws SQLException,RemoteException;
    public Vector getBatch(int progId)throws SQLException,RemoteException;
    public Vector getStudent(int batchId)throws SQLException,RemoteException;
    public int deleteFaculty (int facId)throws SQLException,RemoteException;
    public int deleteDepartment(int deptId)throws SQLException,RemoteException;
    public int deleteProgram(int progId)throws SQLException,RemoteException;
    public int deleteBatch(int batchId)throws SQLException,RemoteException;
    public int deleteStudent(int stdId)throws SQLException,RemoteException;
    public int updateFaculty(int facId, String facName,String remarks)throws SQLException,RemoteException;
    public int updateDepartment(int deptId,String deptName,String remarks)throws SQLException,RemoteException;
    public int updateProgram(int progId, String progName, String durationInSem, String Remarks)throws SQLException,RemoteException;
    public int updateBatch(int batchId, String batchYear,String Shift,String groupDesc,String remarks )throws SQLException,RemoteException;
    public int updateStudent(int stdId,String stdName,String fName,String surName, String rollNo, String remarks)throws SQLException,RemoteException;
    public int addFaculty (String facName,String remarks)throws SQLException,RemoteException;
    public int addDepartment(int facId, String deptName, String remarks)throws SQLException,RemoteException;
    public int addProgram(int deptId, String progName,String durationInSem, String Remarks)throws SQLException,RemoteException;
    public int addBatch(int progId, String batchYear, String shift, String groupDesc,String remarks)throws SQLException,RemoteException;
    public int addStudent(int batchId, String stdName, String fName, String surName, String rollno, String Remarks)throws SQLException,RemoteException;
}