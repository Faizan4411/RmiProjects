/**
 *
 * @author Ntech
 */
public class FacultyBean {
    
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
  
   
    
    public String toString (){
    
        return facName;
    
    }
    
}
