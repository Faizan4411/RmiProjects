/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class FacultyBean implements Serializable{
    
private int facId;

private String facName;

private String remarks;

public void setFacId(int facId){

this.facId=facId;

}


public int getFacId(){

return facId;

}


public String getFacName(){

return facName;

}

public void setFacName(String facName){

this.facName=facName;

}

public String getRemarks(){

return remarks;

}

public void setRemarks(String remarks){

this.remarks=remarks;


}
  
    public static void main(String arg[]){
    
        FacultyBean ob=new FacultyBean();
    
    }
    
@Override
    public String toString (){
    
        return facName;
    
    }
    
}
