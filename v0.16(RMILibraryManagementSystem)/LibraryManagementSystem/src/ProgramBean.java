import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class ProgramBean implements Serializable{
    
    private int deptId;
    
    private int progId;
    
    private String progName;
    
    private String durationInSem;
    
    private String remarks;
    
    
    public void setDeptId(int deptId){
    
        this.deptId=deptId;
    
    }
    
    public int getDeptId(){
    
        return deptId;
    
    }
    
    public void setProgId(int progId){
    
        this.progId=progId;
    }
    
    public int getProgId(){
    
        return progId;
    }        
            
    public void setProgName(String progName){
    
        this.progName=progName;
    
    }
    
    public String getProgName(){
    
        return progName;
    
    }
    
    public void setDurationInSem(String durationInSem){
    
        this.durationInSem=durationInSem;
    }
    
    public String getDurationInSem(){
    
        return durationInSem;
    }
    
    public void setRemarks(String remarks){
    
        this.remarks=remarks;
    }
    
    public String getRemarks(){
    
        return remarks;
    }
    
    @Override
    public String toString(){
    
    
        return progName;
    }
    
    
    
}
