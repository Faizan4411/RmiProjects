/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.*;
/**
 *
 * @author Faizan hussain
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
