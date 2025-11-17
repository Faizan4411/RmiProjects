import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class BookIssueBean implements Serializable {
    
    private int facId;
    private int DeptId;
    private int progId;
    private int batchId;
    private String rollNo;
    private int stdId;
    private String stdName;
    private String fName;
    private String shift;
    private String group;
    private String surName;
    
    private int bookId;
    private String authorEditor;
    private String volumeEdition;
    private String yearOfPublish;
    
    private int bookIssueId;
    private java.util.Date dateOfIssue;
    private String dateOfReturn;
    private  int fine;
    private String remarks;
    
    public void setFacId(int facId){
    
        this.facId=facId;
        
    }
    public int getFacId(){
    
        return facId;
    }
    
    public void setDeptId(int deptId){
    
        this.DeptId=deptId;
        
    }
    public int getDeptId(){
    
        return DeptId;
    }
    
    public void setProgId(int progId){
    
        this.progId=progId;
    }
    public int getProgId(){
    
        return progId;
    }
    
    public void setBatchId(int batchId){
    
        this.batchId=batchId;
    }   
    public int getBatchId(){
    
        return batchId;
    }
    
    public void setRollNO(String rollNO){
    
        this.rollNo=rollNO;
    }
    public String getRollNO(){
    
        return rollNo;
    }
    
    public void setStdId(int stdId){
    
        this.stdId=stdId;
    }
    public int getStdId(){
    
        return stdId;
    }
    
    public void setStdName(String stdName){
    
        this.stdName=stdName;
    }
    public String getstdName(){
    
        return stdName;
    }
    
    public void setFName(String fName){
    
        this.fName=fName;
    }
    public String getFName(){
    
        return fName;
    }
    
    public void setShift(String shift){
    
        this.shift=shift;
    }
    public String getShift(){
    
        return shift;
    }
    
    public void setGroup(String group){
    
        this.group=group;
    }
    public String getGroup(){
    
        return group;
    }
    
    public void setSurName(String surName){
    
        this.surName=surName;
    }
    public String getSurName(){
    
        return surName;
    }
    
    public void setBookId(int bookId){
    
        this.bookId=bookId;
    }
    public int getBookId(){
    
        return bookId;
    }
    
    public void setAuthorEditor(String authorEditor){
    
        this.authorEditor=authorEditor;
    }
    public String getAuthorEditor(){
    
        return authorEditor;
    }
    
    public void setVolumeEdition(String volumeEdition){
    
        this.volumeEdition=volumeEdition;
    }
    public String getVolumeEdition(){
    
        return volumeEdition;
    }
    
    public void setYearOfPublish(String yearOfPublish){
    
        this.yearOfPublish=yearOfPublish;
    }
    public String getYearOfPublish(){
    
        return yearOfPublish;
    }
    
    public void setBookIssueId(int bookIssueId){
    
        this.bookIssueId=bookIssueId;
    }
    public int getBookIssueId(){
    
        return bookIssueId;
    }
    
    public void setDateOfIssued(java.util.Date dateOfIssue){
    
        this.dateOfIssue=dateOfIssue;
    }
    public java.util.Date getDateOfIssued(){
    
        return dateOfIssue;
    }
    
    public void setDateOfReturn(String dateOfReturn){
    
        this.dateOfReturn=dateOfReturn;
    }
    public String getDateOfReturn(){
    
        return dateOfReturn;
    }
    
    public void setFine(int fine){
    
        this.fine=fine;
    }
    public int getFine(){
    
        return fine;
    }
    
    public void setRemarks(String remarks){
    
        this.remarks=remarks;
    }
    public String getRemarks(){
    
        return remarks;
    }
    
    @SuppressWarnings("override")
    public String toString(){
        
        if(dateOfIssue==null)return "null";
        
            java.text.SimpleDateFormat f=new java.text.SimpleDateFormat("dd-MMM-yyyy");
            String d=f.format(dateOfIssue);
            return d;
    }
    
    
    
}
