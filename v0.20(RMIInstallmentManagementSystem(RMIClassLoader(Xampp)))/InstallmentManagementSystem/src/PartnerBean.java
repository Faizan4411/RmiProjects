import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class PartnerBean implements Serializable {
    
    public int partnerId;
    public String partnerName;
    public String fname;
    public String surname;
    public String mobileNo;
    public String address;
    public String remarks;
    
    public void setPartnerId(int partnerId){
    
        this.partnerId=partnerId;
    }
    public int getPartnerId(){
    
        return partnerId;
    }
    
    public void setPartnerName(String partnerName){
        
        this.partnerName=partnerName;
    }
    public String getPartnerName(){
    
        return partnerName;
    }
    
    public void setFName(String fname){
    
        this.fname=fname;
    }
    public String getFName(){
    
        return fname;
    }
    
    public void setSurname(String surname){
    
        this.surname=surname;
    }
    public String getSurname(){
    
        return surname;
    }
    
    public void setMobileNo(String mobileNo){
    
        this.mobileNo=mobileNo;
    }
    public String getMobileNo(){
    
        return mobileNo;
                
    }
    
    public void setAddress(String address){
    
        this.address=address;
    }
    public String getAddress(){
    
        return address;
    }
    
    public void setRemarks(String remarks){
    
        this.remarks=remarks;
    }
    public String getRemarks(){
    
        return remarks;
    }
    
    @Override
    public String toString(){
    
        return partnerName;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
