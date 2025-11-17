import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class InstallmentsBean implements Serializable {
    
    private int orderId;
    private int installmentId;
    private int seatNo;
    private String orderDate;
    private int payment;
    private int total;
    private int remainder;
    private String remarks;
    
    public void setOrderId(int orderId){
    
        this.orderId=orderId;
    }
    public int getOrderId(){
    
        return orderId;
    }
    
    public void setInstallmentId(int installmentId){
    
        this.installmentId=installmentId;
    }
    public int getInstallmentId(){
    
        return installmentId;
    }
    
    public void setSeatNo(int seatNo){
    
        this.seatNo=seatNo;
    }
    public int getSeatNO(){
    
        return seatNo;
    }
    
    public void setOrderDate(String orderDate){
    
        this.orderDate=orderDate;
    }
    public String getOrderDate(){
    
        return orderDate;
    }
    
    public void setPayment(int payment){
    
        this.payment=payment;
    }
    public int getPayment(){
    
        return payment;
    }
    
    public void setTotal(int total){
    
        this.total=total;
    }
    public int getTotal(){
    
        return total;
    }
    
    public void setRemainder(int remainder){
    
        this.remainder=remainder;
    }
    public int getRemainder(){
    
        return remainder;
    }
    
    public void setRemarks(String remarks){
    
        this.remarks=remarks;
    }
    public String getRemarks(){
    
      return remarks;
    }
    
    public String toStirng(){
    
        return orderDate;
    }
    
    @Override
    public String toString(){
    
        return orderDate;
    }
}
