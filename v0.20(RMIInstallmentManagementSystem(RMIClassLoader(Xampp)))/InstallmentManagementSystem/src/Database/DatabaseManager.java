import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;
import javax.swing.*;

/**
 *
 * @author Faizan Hussain
 */
public class DatabaseManager implements Serializable {
    
        private static Connection con;
    
    static{
    
    
        try{
            
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            
            
               System.out.println("Successfully connection with Database 1");
            
                        
            String file="D:\\Database\\InstallmentMobile.accdb";
        
            con=DriverManager.getConnection("jdbc:ucanaccess://"+file);
        
            
        
           
        
            System.out.println("Successfully connection with Database 2");
            
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    
    }
    
    public static Vector getPartner()throws Exception{
    
        String query="Select * from partner";
        
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{
        
            st=con.createStatement();
            result=st.executeQuery(query);
            
            Vector v=new Vector();
            
            while(result.next()){
            
                PartnerBean bean=new PartnerBean();
                
                bean.setPartnerId(result.getInt("partner_id"));
                bean.setPartnerName(result.getString("partner_name"));
                bean.setFName(result.getString("father_name"));
                bean.setSurname(result.getString("surname"));
                bean.setMobileNo(result.getString("mobile_no"));
                bean.setAddress(result.getString("address"));
                bean.setRemarks(result.getString("remarks"));
                
                 v.addElement(bean);
            }
            return v;
        
        
        
        }finally{
            
            if(st!=null)st.close();
            if(result!=null)result.close();
            
    
        }
        
    
    }
    
    public static Vector getCustomer(int partner)throws Exception{
    
        String query="select * from customer where partner_id="+partner;
        
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{
            
            st=con.createStatement();
            result=st.executeQuery(query);
            
            Vector v=new Vector();
            
            while(result.next()){
            
                CustomerBean bean=new CustomerBean();
                
                bean.setPartnerId(result.getInt("partner_id"));
                bean.setCustomerId(result.getInt("customer_id"));
                bean.setCustormerName(result.getString("customer_name"));
                bean.setFname(result.getString("father_name"));
                bean.setMobileNO(result.getString("mobile_no"));
                bean.setAddress(result.getString("address"));
                bean.setRemarks(result.getString("remarks"));
                v.addElement(bean);
            }
            return v;
        
        }finally{
        
            if(st!=null)st.close();
            if(result!=null)result.close();
        }
    
    }
    
    public static Vector getOrder(int customer)throws Exception{
    
        String query="select * from order where customer_id="+customer;
        
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        try{
            
            st=con.createStatement();
            result=st.executeQuery(query);
            
            Vector v=new Vector();
            
            while(result.next()){
            
                OrderBean bean=new OrderBean();
                
                bean.setCustomerId(result.getInt("customer_id"));
                bean.setOrderId(result.getInt("order_id"));
                bean.setMobileModel(result.getString("mobile_model"));
                bean.setMonthLimit(result.getString("month_limit"));
                bean.setAdvancePayment(result.getInt("advance_payment"));
                bean.setKisitLimit(result.getInt("kisit_limit"));
                bean.setInvest(result.getInt("invest"));
                bean.setProfit(result.getInt("profit"));
                bean.setPayDate(result.getString("pay_date"));
                bean.setRemarks(result.getString("remarks"));
                
                v.addElement(bean);
            }
            return v;
        
        
        }finally{
    
        if(st!=null)st.close();
        if(result!=null)result.close();
    }
    
    }
    
    public static Vector getInstallments(int orderId)throws Exception{
    
        String query="select * from installments where order_id= "+orderId;
        
        System.out.println(query);
        
        Statement st=null;
        ResultSet result=null;
        
        
        try{
            st=con.createStatement();
            result=st.executeQuery(query);
            
            Vector v=new Vector();
            
            while(result.next()){
            
                InstallmentsBean bean=new InstallmentsBean();
                
                bean.setOrderId(result.getInt("order_id"));
                bean.setInstallmentId(result.getInt("installment_id"));
                bean.setSeatNo(result.getInt("seat_no"));
                bean.setOrderDate(result.getString("order_date"));
                bean.setPayment(result.getInt("payment"));
                bean.setTotal(result.getInt("total"));
                bean.setRemainder(result.getInt("remainder"));
                bean.setRemarks(result.getString("remarks"));
                
                v.addElement(bean);
            
            }
            return v;
        
        
        }finally{
        
            if(st!=null)st.close();
            if(result!=null)result.close();
        }
    
    
    }
    
    public static int deletePartner(int partnerId)throws Exception{// deletePartner state
    
        String query="delete from partner where partner_id="+partnerId;
        
        System.out.println(query);
        
        Statement st=null;
       
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
            
        }finally{
        
            if(st!=null)st.close();   
        }
    
    }// deletePartner End
    
    public static int deleteCustomer(int customerId)throws Exception{// deleteCustomer state
    
        String query="delete from customer where customer_id="+customerId;
        
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            
            return rows;
        }finally{
        
            if(st!=null)st.close();
        }
    }// deleteCustomer End
    
    public static int deleteOrder(int orderId)throws Exception{// deleteOrder state
    
        String query="delete from order where order_id="+orderId;
        
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
            
        }finally{
        
            if(st!=null)st.close();
        }
    }// deleteOrder End
    
    public static int deleteInstallments(int installmentId)throws Exception{
    
        String query="delete from installments where installment_id="+installmentId;
        
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    
    }
    
    public static int UpdatePartner(int partnerId, String partnerName,String fName,String surname,String mobileNO,String address,String remarks)throws Exception{
    
        String query="update partner set partner_name= '"+partnerName+"', father_name= '"+fName+"', surname='"+surname+"', mobile_no='"+mobileNO+"', address='"+address+"', remarks='"+remarks+"' where partner_id = "+partnerId;
              
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    
        
    }
    
    public static int UpdateCustomer(int customerId, String customer_name, String fname, String mobileNo, String address, String remarks )throws Exception{
    
        String query="update customer set customer_name='"+customer_name+"', father_name='"+fname+"', mobile_no='"+mobileNo+"', address='"+address+"', remarks='"+remarks+"' where customer_id= "+customerId;
        
        System.out.println(query);
        
        Statement st=null;
        
        try{
        
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    }
    
    public static int UpdateOrder(int orderId, String mobileModel, String monthLimit, int advancePayment, int kisitLimit, int invest, int profit, String payDate, String remarks)throws Exception{
    
        String query="update order set mobile_model='"+mobileModel+"', month_limit='"+monthLimit+"', advance_payment="+advancePayment+", kisit_limit='"+kisitLimit+"', invest="+invest+", profit="+profit+", pay_date='"+payDate+"', remarks='"+remarks+"'  where order_id="+orderId;
        
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    }
    
    public static int UpdateInstallments(int installmentId, int seatNO, String orderDate, int payment, int total,int remainder, String remarks)throws Exception{
    
        String query="update installments set seat_no="+seatNO+", order_date='"+orderDate+"', payment="+payment+", total="+total+", remainder="+remainder+" , remarks='"+remarks+"'  where  installment_id ="+installmentId;
    
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    }
    
    public static int AddPartner(String partnerName, String fName, String surname, String mobileNo, String address , String remarks)throws Exception{
    
        String query="insert into partner (partner_name, father_name, surname, mobile_no, address, remarks) Values ('"+partnerName+"', '"+fName+"', '"+surname+"', '"+mobileNo+"', '"+address+"', '"+remarks+"' )";
        
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    }
    
    public static int addCustomer(int partnerId, String customerName, String fName, String mobileNO, String address, String remarks)throws Exception{
    
        String query="insert into customer (partner_id, customer_name, father_name, mobile_no, address, remarks) values ("+partnerId+", '"+customerName+"', '"+fName+"', '"+mobileNO+"', '"+address+"', '"+remarks+"' )";
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
    }
    
    public static int addOrder(int customerId,String mobileModel, String monthLimit, int advancePayment, int kisitLimit, int invest, int profit, String payDate, String remarks)throws Exception{
    
        String query="insert into order (customer_id, mobile_model, month_limit, advance_payment, kisit_limit, invest , profit, pay_date, remarks) values ("+customerId+", '"+mobileModel+"', '"+monthLimit+"', "+advancePayment+", "+kisitLimit+", "+invest+", "+profit+", '"+payDate+"', '"+remarks+"'    )";
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}   
    }
    
    public static int addInstallments(int orderId, int seatNo,String orderDate,int payment, int total, int remainder,String remarks)throws Exception{
    
        String query="insert into installments (order_id, seat_no, order_date, payment, total, remainder, remarks  ) values ("+orderId+", "+seatNo+", '"+orderDate+"', "+payment+", "+total+", "+remainder+", '"+remarks+"' )";
        System.out.println(query);
        
        Statement st=null;
        
        try{
            st=con.createStatement();
            int rows=st.executeUpdate(query);
            return rows;
        
        }finally{if(st!=null)st.close();}
        
    }
    
     
    public static void main(String arg[]){
    
        DatabaseManager ob=new DatabaseManager();
        
    }
    
}
