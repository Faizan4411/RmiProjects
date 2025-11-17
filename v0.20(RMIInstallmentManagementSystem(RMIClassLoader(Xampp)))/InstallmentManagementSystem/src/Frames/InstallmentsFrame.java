/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;
import BeanClass.CustomerBean;
import BeanClass.InstallmentsBean;
import BeanClass.PartnerBean;
import Database.DatabaseManager;
import javax.swing.JOptionPane;
import java.util.Vector;


/**
 *
 * @author Ntech
 */
public class InstallmentsFrame extends javax.swing.JFrame {

    /**
     * Creates new form InstallmentsFrame
     */
    public InstallmentsFrame() {
        initComponents();
        setTitle("INSTALLMENTS FRMAE");
        setLocation(350, 100);
        setSize(750, 770);
        getPartner();
    }
    
    public void getPartner(){
    
        try{
            Vector v=DatabaseManager.getPartner();
            partnerComboBox.removeAllItems();
            
            for(int i=0; i<v.size(); i++){
            
                PartnerBean bean=(PartnerBean)v.elementAt(i);
                partnerComboBox.addItem(bean);
            }
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
    }
    
    public void getCustomer(){
    
        PartnerBean bean=(PartnerBean)partnerComboBox.getSelectedItem();
        
        if(bean==null)return;
        try{
            Vector v=DatabaseManager.getCustomer(bean.getPartnerId());
            customerComboBox.removeAllItems();
            
            for(int i=0; i<v.size(); i++){
            
                CustomerBean custBean=(CustomerBean)v.elementAt(i);
                customerComboBox.addItem(custBean);
            }
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
    }
    
    public void getList(){
        
        CustomerBean bean=(CustomerBean)customerComboBox.getSelectedItem();
        
        if(bean==null)return;
    
        try{
            Vector v=DatabaseManager.getInstallments(bean.getCustomerId());
            orderDateList.setListData(v);
        
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
    }
    
    public void clear(){
           
        installmentIdTextField.setText("");
        seatNumberTextField.setText("");
        orderDateTextField.setText("");
        paymentTextField.setText("");
        totalTextField.setText("");
        remainderTextField.setText("");
        remarksTextArea.setText("");
    }
    
    public void addRecord(){
        
        CustomerBean bean=(CustomerBean)customerComboBox.getSelectedItem();
        
        if(bean==null)return;
    
        String orderDate=orderDateTextField.getText();
        String remarks=remarksTextArea.getText();
        int seatNumber=Integer.parseInt(seatNumberTextField.getText());
        int payment=Integer.parseInt(paymentTextField.getText());
        int total=Integer.parseInt(totalTextField.getText());
        int remainder=Integer.parseInt(remainderTextField.getText());
        
        try{
            int rows=DatabaseManager.addInstallments(bean.getCustomerId(), seatNumber, orderDate, payment, total, remainder, remarks);
            
            if(rows>=1){
            
                JOptionPane.showMessageDialog(this,rows+" Record add");
                clear();
                getList();
            }
            
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
    }
    
    public void updateRecord(){
    
        InstallmentsBean bean=(InstallmentsBean)orderDateList.getSelectedValue();
        
        if(bean==null)return;
            
        String orderDate=orderDateTextField.getText();
        String remarks=remarksTextArea.getText();
        int seatNumber=Integer.parseInt(seatNumberTextField.getText());
        int payment=Integer.parseInt(paymentTextField.getText());
        int total=Integer.parseInt(totalTextField.getText());
        int remainder=Integer.parseInt(remainderTextField.getText());
        
        try{
            int rows=DatabaseManager.UpdateInstallments(bean.getInstallmentId(), seatNumber, orderDate, payment, total, remainder, remarks);
        
            if(rows>=1){
            
                JOptionPane.showMessageDialog(this,rows+" Record update");
                clear();
                getList();
            }
        
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
    }
    
    public void deleteRecord(){
    
        InstallmentsBean bean=(InstallmentsBean)orderDateList.getSelectedValue();
        
        if(bean==null)return;
        
        try{
            int rows=DatabaseManager.deleteInstallments(bean.getInstallmentId());
        
            if(rows>=1){
            
                JOptionPane.showMessageDialog(this,rows+" Record delete");
                clear();
                getList();
            }
        
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.getMessage();}
    
    }
    
    

    /**
     * This method is called from within the constructor to initialize the .
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        partnerComboBox = new javax.swing.JComboBox();
        customerComboBox = new javax.swing.JComboBox();
        seatNumberTextField = new javax.swing.JTextField();
        orderDateTextField = new javax.swing.JTextField();
        paymentTextField = new javax.swing.JTextField();
        totalTextField = new javax.swing.JTextField();
        remainderTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        remarksTextArea = new javax.swing.JTextArea();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        orderDateList = new javax.swing.JList();
        installmentIdTextField = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();

        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("PARTNER");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(60, 90, 90, 60);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("CUSTOMER");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(40, 160, 110, 60);

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("SEAT NUMBER");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(280, 250, 101, 60);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("ORDER DATE");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(60, 320, 90, 60);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("PAYMENT");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(280, 320, 100, 60);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("TOTAL");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(70, 390, 80, 60);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("REMAINDER");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(290, 390, 90, 60);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("INSTALLMENT ID");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(30, 250, 120, 60);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("REMARKS");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(60, 470, 90, 60);

        partnerComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        partnerComboBox.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                partnerComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(partnerComboBox);
        partnerComboBox.setBounds(160, 90, 340, 60);

        customerComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        customerComboBox.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(customerComboBox);
        customerComboBox.setBounds(160, 160, 340, 60);

        seatNumberTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(seatNumberTextField);
        seatNumberTextField.setBounds(390, 250, 110, 60);

        orderDateTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(orderDateTextField);
        orderDateTextField.setBounds(160, 320, 110, 60);

        paymentTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(paymentTextField);
        paymentTextField.setBounds(390, 320, 110, 60);

        totalTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(totalTextField);
        totalTextField.setBounds(160, 390, 110, 60);

        remainderTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(remainderTextField);
        remainderTextField.setBounds(390, 390, 110, 60);

        remarksTextArea.setColumns(20);
        remarksTextArea.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        remarksTextArea.setRows(5);
        jScrollPane1.setViewportView(remarksTextArea);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(160, 470, 340, 120);

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("ADD");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(100, 600, 93, 50);

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("UPDATE");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(200, 600, 93, 50);

        deleteButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        deleteButton.setText("DELETE");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(300, 600, 93, 50);

        clearButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(400, 600, 93, 50);

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("BACK");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        getContentPane().add(backButton);
        backButton.setBounds(540, 600, 90, 50);

        orderDateList.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        orderDateList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            @Override
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                orderDateListValueChanged(evt);
            }
        });
        jScrollPane2.setViewportView(orderDateList);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(510, 90, 150, 500);

        installmentIdTextField.setEnabled(false);
        getContentPane().add(installmentIdTextField);
        installmentIdTextField.setBounds(160, 250, 110, 60);

        jLabel10.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("ORDER DATE");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(510, 40, 150, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void partnerComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_partnerComboBoxActionPerformed
        // TODO add your handling code here:
        getCustomer();
    }//GEN-LAST:event_partnerComboBoxActionPerformed

    private void customerComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerComboBoxActionPerformed
        // TODO add your handling code here:
        getList();
    }//GEN-LAST:event_customerComboBoxActionPerformed

    private void orderDateListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_orderDateListValueChanged
        // TODO add your handling code here:
        
        InstallmentsBean bean=(InstallmentsBean)orderDateList.getSelectedValue();
        
        if(bean==null)return;
        
        installmentIdTextField.setText(""+bean.getInstallmentId());
        seatNumberTextField.setText(""+bean.getSeatNO());
        orderDateTextField.setText(bean.getOrderDate());
        paymentTextField.setText(""+bean.getPayment());
        totalTextField.setText(""+bean.getTotal());
        remainderTextField.setText(""+bean.getRemainder());
        remarksTextArea.setText(bean.getRemarks());
        
    }//GEN-LAST:event_orderDateListValueChanged

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        // TODO add your handling code here:
        hide();
    }//GEN-LAST:event_backButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        // TODO add your handling code here:
        clear();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
        // TODO add your handling code here:
        addRecord();
    }//GEN-LAST:event_addButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        // TODO add your handling code here:
        updateRecord();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        // TODO add your handling code here:
        deleteRecord();
    }//GEN-LAST:event_deleteButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(InstallmentsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new InstallmentsFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JButton backButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JComboBox customerComboBox;
    private javax.swing.JButton deleteButton;
    private javax.swing.JTextField installmentIdTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JList orderDateList;
    private javax.swing.JTextField orderDateTextField;
    private javax.swing.JComboBox partnerComboBox;
    private javax.swing.JTextField paymentTextField;
    private javax.swing.JTextField remainderTextField;
    private javax.swing.JTextArea remarksTextArea;
    private javax.swing.JTextField seatNumberTextField;
    private javax.swing.JTextField totalTextField;
    private javax.swing.JButton updateButton;
    // End of variables declaration//GEN-END:variables
}
