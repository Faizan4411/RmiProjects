/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;
import BeanClass.CustomerBean;
import BeanClass.OrderBean;
import BeanClass.PartnerBean;
import Database.DatabaseManager;
import javax.swing.JOptionPane;
import java.util.Vector;

/**
 *
 * @author Ntech
 */
public final class OrderFrame extends javax.swing.JFrame {

    /**
     * Creates new form OrderFrame
     */
    public OrderFrame() {
        initComponents();
        setTitle("ORDER FRMAE");
        setLocation(350, 100);
        setSize(820, 820);
        getPartner();
    }
    
    public void getPartner(){
    
        try{
            Vector v=DatabaseManager.getPartner();
            partnerIdComboBox.removeAllItems();
            
            for(int i=0; i<v.size(); i++){
            
                PartnerBean bean=(PartnerBean)v.elementAt(i);
                partnerIdComboBox.addItem(bean);
            }
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace(); }
    }
    
    public void getCustomer(){
    
        PartnerBean bean=(PartnerBean)partnerIdComboBox.getSelectedItem();
        
        if(bean==null)return;
        
        try{
            
            Vector v=DatabaseManager.getCustomer(bean.getPartnerId());
            customerIdComboBox.removeAllItems();
            
            for(int i=0; i<v.size(); i++){
            
                CustomerBean custBean=(CustomerBean)v.elementAt(i);
                customerIdComboBox.addItem(custBean);
            }
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace(); }
    }
    
    public void getList(){
    
        CustomerBean bean=(CustomerBean)customerIdComboBox.getSelectedItem();
        
        if(bean==null)return;
        
        try{
            Vector v=DatabaseManager.getOrder(bean.getCustomerId());
            mobileModelList.setListData(v);
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace(); }
    }
    
    public void clear(){
         
        orderIdTextField.setText("");
        mobileModelTextField.setText("");
        monthLimitTextField.setText("");
        advancePaymentTextField.setText("");
        kisitLimitTextField.setText("");
        investTextField.setText("");
        profitTextField.setText("");
        payDateTextField.setText("");
        remarksTextArea.setText("");
    }
    
    public void addRecord(){
    
        CustomerBean bean=(CustomerBean)customerIdComboBox.getSelectedItem();
        
        if(bean==null)return;
        
        String mobileModel=mobileModelTextField.getText();
        String monthLimit=monthLimitTextField.getText();
        String payDate=payDateTextField.getText();
        String remarks=remarksTextArea.getText();
        
        int advancePayment=Integer.parseInt(advancePaymentTextField.getText());
        int kisitLimit=Integer.parseInt(kisitLimitTextField.getText());
        int invest=Integer.parseInt(investTextField.getText());
        int profit=Integer.parseInt(profitTextField.getText());
        
        try{
            int rows=DatabaseManager.addOrder(bean.getCustomerId(), mobileModel, monthLimit, advancePayment, kisitLimit, invest, profit, payDate, remarks);
        
            if(rows>=1){
            
                JOptionPane.showMessageDialog(this,rows+" Record add");
                clear();
                getList();
            }
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace(); }
    }
    
    public void updateRecord(){
        
        OrderBean bean=(OrderBean)mobileModelList.getSelectedValue();
        
        if(bean==null)return;
    
                
        String mobileModel=mobileModelTextField.getText();
        String monthLimit=monthLimitTextField.getText();
        String payDate=payDateTextField.getText();
        String remarks=remarksTextArea.getText();
        
        int advancePayment=Integer.parseInt(advancePaymentTextField.getText());
        int kisitLimit=Integer.parseInt(kisitLimitTextField.getText());
        int invest=Integer.parseInt(investTextField.getText());
        int profit=Integer.parseInt(profitTextField.getText());
        
        try{
            int rows=DatabaseManager.UpdateOrder(bean.getOrderId(), mobileModel, monthLimit, advancePayment, kisitLimit, invest, profit, payDate, remarks);
        
            if(rows>=1){
            
                JOptionPane.showMessageDialog(this,rows+" Record Update");
                clear();
                getList();
            }
        
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace(); }
    }
    
    public void deleteRecord(){
    
        OrderBean bean=(OrderBean)mobileModelList.getSelectedValue();
        
        if(bean==null)return;
        
        try{
            int rows=DatabaseManager.deleteOrder(bean.getOrderId());
            
            if(rows>=1){JOptionPane.showMessageDialog(this,rows+" Record delete");
            clear();
            getList();}
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace(); }
    }
    
  
    /**
     * This method is called from within the constructor to initialize the form.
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
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        partnerIdComboBox = new javax.swing.JComboBox();
        customerIdComboBox = new javax.swing.JComboBox();
        orderIdTextField = new javax.swing.JTextField();
        mobileModelTextField = new javax.swing.JTextField();
        monthLimitTextField = new javax.swing.JTextField();
        advancePaymentTextField = new javax.swing.JTextField();
        investTextField = new javax.swing.JTextField();
        kisitLimitTextField = new javax.swing.JTextField();
        payDateTextField = new javax.swing.JTextField();
        profitTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        remarksTextArea = new javax.swing.JTextArea();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        mobileModelList = new javax.swing.JList();
        jLabel12 = new javax.swing.JLabel();

        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("PARTNER");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(80, 90, 90, 60);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("CUSTOMER");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(70, 160, 100, 60);

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("ORDER ID");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(90, 240, 80, 60);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("MOBILE MODEL");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(30, 310, 130, 60);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("MONTH LIMIT");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(310, 310, 100, 60);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("ADVANCE PAYMENT");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 380, 150, 60);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("KISIT LIMIT");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(330, 380, 80, 60);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("INVEST");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(340, 240, 70, 60);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("PROFIT");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(340, 450, 70, 60);

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("PAY DATE");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(70, 450, 90, 60);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("REMARKS");
        getContentPane().add(jLabel11);
        jLabel11.setBounds(80, 520, 90, 60);

        partnerIdComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        partnerIdComboBox.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                partnerIdComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(partnerIdComboBox);
        partnerIdComboBox.setBounds(180, 90, 360, 60);

        customerIdComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        customerIdComboBox.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerIdComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(customerIdComboBox);
        customerIdComboBox.setBounds(180, 160, 360, 60);

        orderIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        orderIdTextField.setEnabled(false);
        getContentPane().add(orderIdTextField);
        orderIdTextField.setBounds(180, 240, 130, 60);

        mobileModelTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(mobileModelTextField);
        mobileModelTextField.setBounds(180, 310, 130, 60);

        monthLimitTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(monthLimitTextField);
        monthLimitTextField.setBounds(420, 310, 120, 60);

        advancePaymentTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(advancePaymentTextField);
        advancePaymentTextField.setBounds(180, 380, 130, 60);

        investTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(investTextField);
        investTextField.setBounds(420, 240, 120, 60);

        kisitLimitTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(kisitLimitTextField);
        kisitLimitTextField.setBounds(420, 380, 120, 60);

        payDateTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(payDateTextField);
        payDateTextField.setBounds(180, 450, 130, 60);

        profitTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(profitTextField);
        profitTextField.setBounds(420, 450, 120, 60);

        remarksTextArea.setColumns(20);
        remarksTextArea.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        remarksTextArea.setRows(5);
        jScrollPane1.setViewportView(remarksTextArea);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(180, 520, 360, 130);

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("ADD");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(150, 660, 61, 50);

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("UPDATE");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(250, 660, 87, 50);

        deleteButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        deleteButton.setText("DELETE");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(350, 660, 85, 50);

        clearButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(450, 660, 79, 50);

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("BACK");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        getContentPane().add(backButton);
        backButton.setBounds(570, 660, 71, 50);

        mobileModelList.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        mobileModelList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            @Override
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                mobileModelListValueChanged(evt);
            }
        });
        jScrollPane2.setViewportView(mobileModelList);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(550, 90, 150, 560);

        jLabel12.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel12.setText("MOBILE MODEL");
        getContentPane().add(jLabel12);
        jLabel12.setBounds(550, 50, 150, 30);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void partnerIdComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_partnerIdComboBoxActionPerformed
        // TODO add your handling code here:
        
        getCustomer();
    }//GEN-LAST:event_partnerIdComboBoxActionPerformed

    private void customerIdComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerIdComboBoxActionPerformed
        // TODO add your handling code here:
        getList();
    }//GEN-LAST:event_customerIdComboBoxActionPerformed

    private void mobileModelListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_mobileModelListValueChanged
        // TODO add your handling code here:
        
        OrderBean bean=(OrderBean)mobileModelList.getSelectedValue();
        
        if(bean==null)return;
        
        orderIdTextField.setText(""+bean.getOrderId());
        mobileModelTextField.setText(bean.getMobileMOdel());
        monthLimitTextField.setText(bean.getMonthLimit());
        advancePaymentTextField.setText(""+bean.getAdvancePayment());
        kisitLimitTextField.setText(""+bean.getKisitLimit());
        investTextField.setText(""+bean.getInvest());
        profitTextField.setText(""+bean.getProfit());
        payDateTextField.setText(bean.getPayDate());
        remarksTextArea.setText(bean.getRemarks());
        
    }//GEN-LAST:event_mobileModelListValueChanged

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
            java.util.logging.Logger.getLogger(OrderFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        
        java.awt.EventQueue.invokeLater(() -> {
            new OrderFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JTextField advancePaymentTextField;
    private javax.swing.JButton backButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JComboBox customerIdComboBox;
    private javax.swing.JButton deleteButton;
    private javax.swing.JTextField investTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    private javax.swing.JTextField kisitLimitTextField;
    private javax.swing.JList mobileModelList;
    private javax.swing.JTextField mobileModelTextField;
    private javax.swing.JTextField monthLimitTextField;
    private javax.swing.JTextField orderIdTextField;
    private javax.swing.JComboBox partnerIdComboBox;
    private javax.swing.JTextField payDateTextField;
    private javax.swing.JTextField profitTextField;
    private javax.swing.JTextArea remarksTextArea;
    private javax.swing.JButton updateButton;
    // End of variables declaration//GEN-END:variables
}
