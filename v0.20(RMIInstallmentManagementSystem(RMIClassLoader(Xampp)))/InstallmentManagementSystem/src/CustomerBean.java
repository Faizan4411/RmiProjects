import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class CustomerBean implements Serializable {
    
    private int partnerId;
    private int customerId;
    private String customerName;
    private String fname;
    private String mobileNO;
    private String address;
    private String reamrks;
    
    
    public void setPartnerId(int partnerId){
    
        this.partnerId=partnerId;
    }
    public int getPartnerId(){
    
        return partnerId;
    }
    
    public void setCustomerId(int customerId){
    
        this.customerId=customerId;
    }
    public int getCustomerId(){
    
        return customerId;
    }
    
    public void setCustormerName(String customerName){
    
        this.customerName=customerName;
    }
    public String getCustomerName(){
    
        return customerName;
    }
    
    public void setFname(String fname){
    
        this.fname=fname;
    }
    public String getFname(){
    
        return fname;
    }
    
    public void setMobileNO(String mobileNO){
    
        this.mobileNO=mobileNO;
    }
    public String getMobileNo(){
    
        return mobileNO;
    }
    
    public void setAddress(String address){
    
        this.address=address;
    }
    public String getAddress(){
    
       return address;
    }
    
    public void setRemarks(String remarks){
    
        this.reamrks=remarks;
    }
    public String getRemarks(){
    
        return reamrks;
    }
    
    @Override
    public String toString(){
    
        return customerName;
    }
    
    
    
    
    
}
