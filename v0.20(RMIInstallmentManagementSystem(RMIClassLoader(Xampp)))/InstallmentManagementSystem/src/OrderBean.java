import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class OrderBean implements Serializable {
    
    private int customerId;
    private int orderId;
    private String mobileModel;
    private String monthLimit;
    private int advancePayment;
    private int kisitLimit;
    private int invest;
    private int profit;
    private String payDate;
    private String remarks;
    
    public void setCustomerId(int customerId){
    
        this.customerId=customerId;
    }
    public int getCustomerId(){
    
        return customerId;
    }
    
    public void setOrderId(int orderId){
    
        this.orderId=orderId;
    }
    public int getOrderId(){
    
        return orderId;
    }
        
    public void setMobileModel(String mobileModel){
    
        this.mobileModel=mobileModel;
    }
    public String getMobileMOdel(){
    
        return mobileModel;
    }
    
    public void setMonthLimit(String monthLimit){
    
        this.monthLimit=monthLimit;
    }
    public String getMonthLimit(){
    
        return monthLimit;
    }
    
    public void setAdvancePayment(int advancePayment){
    
        this.advancePayment=advancePayment;
    }
    public int getAdvancePayment(){
    
        return advancePayment;
    }
        
    public void setKisitLimit(int kisitLimit){
    
        this.kisitLimit=kisitLimit;
    }
    public int getKisitLimit(){
    
        return kisitLimit;
    }
        
    public void setInvest(int invest){
    
        this.invest=invest;
    }
    public int getInvest(){
    
        return invest;
    }
        
    public void setProfit(int profit){
    
        this.profit=profit;
    }
    public int getProfit(){
    
        return profit;
    }
        
    public void setPayDate(String PayDate){
    
        this.payDate=PayDate;
    }
    public String getPayDate(){
    
        return payDate;
    }
        
    public void setRemarks(String remarks){
    
        this.remarks=remarks;
    }
    public String getRemarks(){
    
        return remarks;
    }
    @Override
    public String toString(){
    
        return mobileModel;
    }
    
}
