/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package frames;
import DecodeAndEncode.Decoder;
import BeanClass.*;
import BeanClass.FacultyBean;
import java.util.Vector;
import frames.Database;
import javax.swing.JOptionPane;
import DecodeAndEncode.*;

/**
 *
 * @author Ntech
 */
public class BatchFrame extends javax.swing.JFrame {

    /**
     * Creates new form BatchFrame
     */
    public BatchFrame() {
        initComponents();
        getFaculty();
     //   shiftComboBox.addItem("MORNING");
     //   shiftComboBox.addItem("EVENING");
    }
    
    public void getFaculty(){
    
       try{
       
           Vector v=Database.database().getFaculty();
           facultyComboBox.removeAllItems();
           
           for(int i=0; i<v.size(); i++){
           
               FacultyBean bean=(FacultyBean)v.elementAt(i);
               facultyComboBox.addItem(bean);
           
           }
           
       
       }catch(Exception e){e.printStackTrace();}
    
    }
    
  private void getDepartment(){
       
        try{
        
            FacultyBean bean=(FacultyBean)facultyComboBox.getSelectedItem();
            
            if(bean==null)return;
            
            Vector v=Database.database().getDepartments(bean.getFacId());
            departmentComboBox.removeAllItems();
            
            for(int i=0; i<v.size(); i++){
            
                DepartmentBean deptBean=(DepartmentBean)v.elementAt(i);
                departmentComboBox.addItem(deptBean);
            
            }
        
        }catch(Exception e){e.printStackTrace();}     
  }
  
  private void getProgram(){
      
        try{
        
            DepartmentBean bean=(DepartmentBean)departmentComboBox.getSelectedItem();
            
            if(bean==null)return;
            
            Vector v=Database.database().getProgram(bean.getDeptId());
            programComboBox.removeAllItems();
            
            for(int i=0; i<v.size(); i++){
            
                ProgramBean progBean=(ProgramBean)v.elementAt(i);
                programComboBox.addItem(progBean);
            }
            
        
        }catch(Exception e){e.printStackTrace();}
        
  }
  
  private void getBathch(){
  
     
      
          ProgramBean bean=(ProgramBean)programComboBox.getSelectedItem();
          
          if(bean==null)return;
          
          try{
          
              Vector v=Database.database().getBatch(bean.getProgId());
              batchList.setListData(v);
          }catch(Exception e){e.printStackTrace();}
          
          
      
  
  }
  
 
  
  private void clear(){
  
        batchIdTextField.setText("");
        batchYearTextField.setText("");
        remarksTextArea.setText("");
        
  }
  
  
  private void addRecord(){
  
      ProgramBean bean=(ProgramBean)programComboBox.getSelectedItem();
      
      if(bean==null)return;
      
      String batchYear=batchYearTextField.getText();
      String shift=(String)shiftComboBox.getSelectedItem();
      String groupDesc=(String)groupComboBox.getSelectedItem();
      String decoderShif = Encoder.shiftEncode(shift);
      String decoderGroup= Encoder.groupEncode(groupDesc);
      String remarks=remarksTextArea.getText();
      
     // String value=Decoder.shiftDecode(decoderGroup);
      
   //   groupComboBox.setSelectedItem(decoderGroup);
      
      
      try{
      
          int rows=Database.database().addBatch(bean.getProgId(),batchYear,decoderShif,decoderGroup, remarks);
      
          if(rows>=1){
          
              JOptionPane.showMessageDialog(this,+rows+" Record Insert ");
              
              clear();
              getBathch();
          
          }
          
          
          
          
      }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
      
  
  }
  
  private void updateRecord(){
      BatchBean bean=(BatchBean)batchList.getSelectedValue();
      
     String shift=(String) shiftComboBox.getSelectedItem();
     String group=(String) groupComboBox.getSelectedItem();
      String decoderShif = Encoder.shiftEncode(shift);
      String decoderGroup= Encoder.groupEncode(group);
     
      
      if(bean==null)return;
      
      try{
      
          int rows=Database.database().updateBatch(bean.getBatchId(),batchYearTextField.getText(),decoderShif,decoderGroup,remarksTextArea.getText());
      
          if(rows>=1){
              
              JOptionPane.showMessageDialog(this,rows+" Update Record");
              getBathch();
          }
      }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
  }
  
  private void deleteRecord(){
  
      BatchBean bean=(BatchBean)batchList.getSelectedValue();
      
      if(bean==null)return;
      
      try{
      
          int rows=Database.database().deleteBatch(bean.getBatchId());
          
          if(rows>=1){
          
              JOptionPane.showMessageDialog(this,rows+" Record delete");
              clear();
              getBathch();
          }
      }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
      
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
        programComboBox = new javax.swing.JComboBox();
        facultyComboBox = new javax.swing.JComboBox();
        departmentComboBox = new javax.swing.JComboBox();
        batchIdTextField = new javax.swing.JTextField();
        batchYearTextField = new javax.swing.JTextField();
        shiftComboBox = new javax.swing.JComboBox();
        groupComboBox = new javax.swing.JComboBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        remarksTextArea = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        batchList = new javax.swing.JList();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Batch");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 40, 938, 88);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("FACULTY");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(50, 160, 90, 17);

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("DEPARTMENT");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 230, 130, 17);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("PROGRAM");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(50, 300, 100, 17);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("BATCH ID");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(50, 380, 90, 17);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("BATCH YEAR");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(30, 440, 120, 17);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("SHIFT");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(260, 400, 70, 17);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("REMARKS");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(80, 480, 70, 17);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("Group");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(480, 400, 98, 30);

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("BATCH YEAR");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(670, 100, 216, 50);

        programComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        programComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                programComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(programComboBox);
        programComboBox.setBounds(160, 290, 520, 40);

        facultyComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        facultyComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                facultyComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(facultyComboBox);
        facultyComboBox.setBounds(160, 150, 520, 40);

        departmentComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        departmentComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                departmentComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(departmentComboBox);
        departmentComboBox.setBounds(160, 220, 520, 40);

        batchIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        batchIdTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batchIdTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(batchIdTextField);
        batchIdTextField.setBounds(160, 370, 90, 40);

        batchYearTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(batchYearTextField);
        batchYearTextField.setBounds(160, 430, 90, 40);

        shiftComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        shiftComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "MORNING", "EVENING", "NOON" }));
        shiftComboBox.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                shiftComboBoxItemStateChanged(evt);
            }
        });
        shiftComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                shiftComboBoxActionPerformed(evt);
            }
        });
        shiftComboBox.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                shiftComboBoxPropertyChange(evt);
            }
        });
        getContentPane().add(shiftComboBox);
        shiftComboBox.setBounds(270, 430, 190, 40);

        groupComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        groupComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "MEDICAL", "ENGINEERING", "COMMERCE", "GENERAL" }));
        groupComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                groupComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(groupComboBox);
        groupComboBox.setBounds(480, 430, 200, 40);

        remarksTextArea.setColumns(20);
        remarksTextArea.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        remarksTextArea.setRows(5);
        jScrollPane1.setViewportView(remarksTextArea);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(160, 480, 520, 142);

        batchList.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        batchList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                batchListValueChanged(evt);
            }
        });
        jScrollPane2.setViewportView(batchList);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(720, 140, 140, 480);

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("Add");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(190, 670, 90, 50);

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("Update");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(310, 670, 90, 50);

        deleteButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        deleteButton.setText("Delete");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(430, 670, 90, 50);

        clearButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(550, 670, 90, 50);

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("Back");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        getContentPane().add(backButton);
        backButton.setBounds(750, 670, 90, 50);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
        
        addRecord();
    }//GEN-LAST:event_addButtonActionPerformed

    private void departmentComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_departmentComboBoxActionPerformed
 
        getProgram();
    }//GEN-LAST:event_departmentComboBoxActionPerformed

    private void facultyComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_facultyComboBoxActionPerformed

        getDepartment();
    }//GEN-LAST:event_facultyComboBoxActionPerformed

    private void programComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_programComboBoxActionPerformed
      
        
        
       ProgramBean bean=(ProgramBean)programComboBox.getSelectedItem();
        
       if(bean==null){return;}
    
        try{
        
           Vector v=Database.database().getBatch(bean.getProgId());
            batchList.setListData(v);
            
        //   shiftComboBox.addItem("M");
         //  shiftComboBox.addItem("E");
           
           
           // groupComboBox.addItem("M");
         //   groupComboBox.addItem("E");
         //   groupComboBox.addItem("C");
         //   groupComboBox.addItem("G");
            
            
        }catch(Exception e){e.printStackTrace(); JOptionPane.showMessageDialog(this,"Error: "+e.getMessage());}
        
        
    }//GEN-LAST:event_programComboBoxActionPerformed

        
    
    private void batchListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_batchListValueChanged
       
        BatchBean bean=(BatchBean)batchList.getSelectedValue();
      
        
        if(bean==null)return;
        
      //  String shift=Decoder.shiftDecode(bean.getShift());
        
      //   shiftComboBox.setSelectedItem(shift);
        
        
        batchIdTextField.setText(""+bean.getBatchId());
        batchIdTextField.setEditable(false);
        batchYearTextField.setText(bean.getBatchYear());
       //  shiftComboBox.setSelectedItem(bean.getShift());
      //  groupComboBox.setSelectedItem(bean.getGroupDesc());
        remarksTextArea.setText(bean.getRemarks());
        
        
        String group=Decoder.groupDecode(bean.getGroupDesc());
        String shift=Decoder.shiftDecode(bean.getShift());
        
        
        groupComboBox.setSelectedItem(group);
       shiftComboBox.setSelectedItem(shift);
        
        
        
        
        
        
        
        
        
    }//GEN-LAST:event_batchListValueChanged

    private void shiftComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_shiftComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_shiftComboBoxActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void shiftComboBoxItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_shiftComboBoxItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_shiftComboBoxItemStateChanged

    private void shiftComboBoxPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_shiftComboBoxPropertyChange
        // TODO add your handling code here:
    }//GEN-LAST:event_shiftComboBoxPropertyChange

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed

       clear();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        
        
        if(updateButton==evt.getSource()){
        
            updateRecord();
        
        }
        
        
        
    }//GEN-LAST:event_updateButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        
        
        if(deleteButton==evt.getSource()){
        
            deleteRecord();
        }
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void batchIdTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batchIdTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_batchIdTextFieldActionPerformed

    private void groupComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_groupComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_groupComboBoxActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BatchFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BatchFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BatchFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BatchFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BatchFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JButton backButton;
    private javax.swing.JTextField batchIdTextField;
    private javax.swing.JList batchList;
    private javax.swing.JTextField batchYearTextField;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton deleteButton;
    private javax.swing.JComboBox departmentComboBox;
    private javax.swing.JComboBox facultyComboBox;
    private javax.swing.JComboBox groupComboBox;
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
    private javax.swing.JComboBox programComboBox;
    private javax.swing.JTextArea remarksTextArea;
    private javax.swing.JComboBox shiftComboBox;
    private javax.swing.JButton updateButton;
    // End of variables declaration//GEN-END:variables
}
