import java.io.*;
/**
 *
 * @author Faizan Hussain
 */
public class BooksBean implements Serializable {
    

    private int bookId;
    
    private int deptId;
    
    private String bookName;
    
    private String authorEditor;
    
    private String volumeEditor;
    
    private int quantity;
    
    private int price;
    
    private String purchaseFrom;
    
    private String dateOfPurchase;
    
    private int isbNo;
    
    private int accessNO;
    
    private String yearOfPublish;
    
    private int numberOfPage;
    
    private String publisherName;

    private String remarks;
    
    public void setBookId(int bookId){
    
        this.bookId=bookId;
    }
    public int getBookId(){
    
        return bookId;
    }
    
    public void setDeptId(int deptId){
    
        this.deptId=deptId;
    }
    public int getDeptId(){
    
        return deptId;
    }
    
    public void setBookName(String bookName){
    
        this.bookName=bookName;
    }
    public String getBookName(){
    
        return bookName;
    }
    
    public void setAuthorEditor(String authorEditor){
    
        this.authorEditor=authorEditor;
    }
    public String getAuthorEditor(){
    
        return authorEditor;
    }
    
    public void setVolumeEditor(String volumeEditor){
    
        this.volumeEditor=volumeEditor;
    }
    public String getVolumeEditor(){
    
        return volumeEditor;
    }
    
    public void setQuantity(int quantity){
    
        this.quantity=quantity;
    }
    public int getQuantity(){
    
        return quantity;
    }
    
    public void setPrice(int price){
    
        this.price=price;
    }
    public int getPrice(){
    
        return price;
    }
    
    public void setPurchaseFrom(String purchaseFrom){
    
        this.purchaseFrom=purchaseFrom;
    }
    public String getPurchaseFrom(){
    
        return purchaseFrom;
    }
    
    public void setDateOfPurchase(String dateOfPurchase){
    
        this.dateOfPurchase=dateOfPurchase;
    }
    public String getDateOfPurchase(){
    
        return dateOfPurchase;
    }
    
    public void setIsbNO(int isbNO){
    
        this.isbNo=isbNO;
    }
    public int getIsbNo(){
    
        return isbNo;
    }
    
    public void setAccessNo(int accessNO){
    
        this.accessNO=accessNO;
    }
    public int getAccessNo(){
    
        return accessNO;
    }
    
    public void setYearOfPublish(String yearOfPublish){
    
        this.yearOfPublish=yearOfPublish;
    }
    public String getYearOfPublish(){
    
        return yearOfPublish;
    }
    
    public void setNumberOfPage(int numberOfPage){
    
        this.numberOfPage=numberOfPage;
    }
    public int getNumberOfPage(){
    
        return numberOfPage;
    }
    
    public void setPublisherName(String publisherName){
    
        this.publisherName=publisherName;
    }
    public String getPublisherName(){
    
        return publisherName;
    }
    
    public void setRemarks(String remarks){
    
        this.remarks=remarks;
    }
    public String getRemarks(){
    
        return remarks;
    }
    
    @Override
    public String toString(){
    
        return bookName;
    }
    
    
}
