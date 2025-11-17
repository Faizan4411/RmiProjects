/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.Vector;
import javax.swing.JOptionPane;

/**
 *
 * @author Ntech
 */
public class TestFrame extends javax.swing.JFrame {

    /**
     * Creates new form TestFrame
     */
    public TestFrame() {
        initComponents();
        getFaculty();
        getFaculty2();
        setLocation(00,00);
        setSize(2000,1200);
        setTitle("BOOK ISSUE");
    }
    
    
    
    private void getFaculty() {

        try {

            Vector v = Database.database().getFaculty();
            facultyIdComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                FacultyBean bean = (FacultyBean) v.elementAt(i);
                facultyIdComboBox.addItem(bean);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
        }

    }
    
    private void getFaculty2(){
    
        
        try {

            Vector v = Database.database().getFaculty();
            facultyId2ComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                FacultyBean bean = (FacultyBean) v.elementAt(i);
                facultyId2ComboBox.addItem(bean);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
        }

    
    }

    private void getDepartment() {

        FacultyBean bean = (FacultyBean) facultyIdComboBox.getSelectedItem();

        if (bean == null) {
            return;
        }

        try {

            Vector v = Database.database().getDepartments(bean.getFacId());
            departmentComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                DepartmentBean deptBean = (DepartmentBean) v.elementAt(i);
                departmentComboBox.addItem(deptBean);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void getDepartment2(){
    
        
        FacultyBean bean = (FacultyBean) facultyId2ComboBox.getSelectedItem();

        if (bean == null) {
            return;
        }

        try {

            Vector v = Database.database().getDepartments(bean.getFacId());
            department2ComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                DepartmentBean deptBean = (DepartmentBean) v.elementAt(i);
                department2ComboBox.addItem(deptBean);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void getProgram() {

        DepartmentBean bean = (DepartmentBean) departmentComboBox.getSelectedItem();

        if (bean == null) {
            return;
        }

        try {

            Vector v = Database.database().getProgram(bean.getDeptId());
            programComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                ProgramBean progBean = (ProgramBean) v.elementAt(i);
                programComboBox.addItem(progBean);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private void getBatch() {

        ProgramBean bean = (ProgramBean) programComboBox.getSelectedItem();

        if (bean == null) {
            return;
        }

        try {

            Vector v = Database.database().getBatch(bean.getProgId());
            batchComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                BatchBean batchBean = (BatchBean) v.elementAt(i);
                batchComboBox.addItem(batchBean);

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void getStudent() {

        BatchBean bean = (BatchBean) batchComboBox.getSelectedItem();

        if (bean == null) {
            return;
        }
        try {

            String shift = Decoder.shiftDecode(bean.getShift());
            String group = Decoder.groupDecode(bean.getGroupDesc());

           shiftTextField.setText(shift);
           groupTextField.setText(group);
           
            shiftTextField.setEditable(false);
            groupTextField.setEditable(false);
           
            Vector v = Database.database().getStudent(bean.getBatchId());
            rollNoComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                StudentBean stdBean = (StudentBean) v.elementAt(i);
                rollNoComboBox.addItem(stdBean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
    private void getBooks(){
    
        
        DepartmentBean bean = (DepartmentBean)department2ComboBox.getSelectedItem();

        if (bean == null)return;
        

        try {

            Vector v = Database.database().getBooks(bean.getDeptId());
            bookTitleComboBox.removeAllItems();

            for (int i = 0; i < v.size(); i++) {

                BooksBean booksBean = (BooksBean) v.elementAt(i);
                bookTitleComboBox.addItem(booksBean);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }
    
    }
    
//    private void getBooksIssued(){
//    
//        
//            BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
//            StudentBean stdBean=(StudentBean)rollNoComboBox.getSelectedItem();
//        
//        if(bean==null)return;
//        
//      
//        
//       try{
//            
//               //        dateOfIssueList.setListData(v);
//        
//
//        
//        }catch(Exception e){JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); e.printStackTrace();}
//        
//        
//        
//        
//    
//    }
    
    
    
    private void clear(){
    
        
        shiftTextField.setText("");
        groupTextField.setText("");
        studentIdTextField.setText("");
        nameTextField.setText("");
        fatherNameTextField.setText("");
        surnameTextField.setText("");
        bookIdTextField.setText("");
        authorEditorTextField.setText("");
        volumeEditionTextField.setText("");
        yearOfPublishTextField.setText("");
        bookIssueIdTextField.setText("");
        dateOfIssuedTextField.setText("");
        dateOfReturnTextField.setText("");
        fineTextField.setText("");
        remarksTextArea.setText("");
        
    
    }
  /*  
        private void addRecord(){
    
          
        BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
        StudentBean stdBean=(StudentBean)rollNoComboBox.getSelectedItem();
        
        if(bean==null || stdBean==null)return;
            
           //  int bookId=Integer.parseInt(bookIdTextField.getText());
          //  int stdId=Integer.parseInt(bookIdTextField.getText());
           // int stdId=Integer.parseInt(bookIssueIdTextField.getText());
            int fine=Integer.parseInt(fineTextField.getText());
            
            String rollNO=(String)rollNoComboBox.getSelectedItem();
           
            
            String name=nameTextField.getText();
        
            String shift=shiftTextField.getText();
            String group=groupTextField.getText();
           
           
           String fatherName=fatherNameTextField.getText();
           String surname=surnameTextField.getText();
           String authorEditor=authorEditorTextField.getText();
           String volumeEtition=volumeEditionTextField.getText();
           String yearOfPublish=yearOfPublishTextField.getText();
           String dateOfIssued=dateOfIssuedTextField.getText();
           String dateOfReturn=dateOfReturnTextField.getText();
           String remarks=remarksTextArea.getText();
        
     
        
        try{
            
            int rows=DatabaseManager.addBookIssue(bean.getBookId(),stdBean.getStdId(),rollNO,name,fatherName,surname,shift,group,authorEditor,volumeEtition,yearOfPublish,dateOfIssued,dateOfReturn,fine,remarks);
            
            if(rows>=1){
                
                JOptionPane.showMessageDialog(this,rows+" Resords Insert");
            
                clear();
                getBooks();
                
            
            }
        }catch(Exception e){JOptionPane.showMessageDialog(this," Error : "+e.getMessage()); e.printStackTrace();}
    }
*/        
    private void updateRecord(){
    
   
        BookIssueBean bean=(BookIssueBean)dateOfIssueList.getSelectedValue();
        
       
        if(bean==null)return;
        
             
              
             
             
            int fine=Integer.parseInt(fineTextField.getText());
            
            
            // String fine=fineTextField.getText();
          
            String dateOfIssued=this.dateOfIssuedTextField.getText();
            String dateOfReturn =this.dateOfReturnTextField.getText();
            String remarks=this.remarksTextArea.getText();
         
        
       try{
       
           int rows=Database.database().updateBookIssue(bean.getBookIssueId(), dateOfIssued, dateOfReturn, fine, remarks);
           
           if(rows>=1){
           
               JOptionPane.showMessageDialog(this,rows+" Update Record");
               clear();
               getBookIsse();
           }
           
       }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
    
    }
        
        
    
        
        
        
    private void deleteRecord(){
  
      BookIssueBean bean=(BookIssueBean)dateOfIssueList.getSelectedValue();
      
      if(bean==null)return;
      
      try{
      
          int rows=Database.database().deleteBookIssued(bean.getBookIssueId());
          
          if(rows>=1){
          
              JOptionPane.showMessageDialog(this,rows+" Record delete");
              clear();
              getBookIsse();
          }
      }catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
      
  }
 
    private void getBookIsse(){
    
        BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
        
        if(bean==null)return;
                
               try{
               
               
                    Vector v=Database.database().getBookIssue(bean.getBookId());
                    dateOfIssueList.setListData(v); 
                    
               } catch(Exception e){JOptionPane.showMessageDialog(this," Error: "+e.getMessage()); e.printStackTrace();}
           
    
    }
    
    
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        facultyId2ComboBox = new javax.swing.JComboBox();
        department2ComboBox = new javax.swing.JComboBox();
        bookTitleComboBox = new javax.swing.JComboBox();
        bookIdTextField = new javax.swing.JTextField();
        authorEditorTextField = new javax.swing.JTextField();
        volumeEditionTextField = new javax.swing.JTextField();
        yearOfPublishTextField = new javax.swing.JTextField();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        bookIssueIdTextField = new javax.swing.JTextField();
        dateOfIssuedTextField = new javax.swing.JTextField();
        dateOfReturnTextField = new javax.swing.JTextField();
        fineTextField = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        remarksTextArea = new javax.swing.JTextArea();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        addButton = new javax.swing.JButton();
        jLabel36 = new javax.swing.JLabel();
        updateButton = new javax.swing.JButton();
        jLabel37 = new javax.swing.JLabel();
        delateButton = new javax.swing.JButton();
        jLabel38 = new javax.swing.JLabel();
        clearButton = new javax.swing.JButton();
        jLabel39 = new javax.swing.JLabel();
        facultyIdComboBox = new javax.swing.JComboBox();
        departmentComboBox = new javax.swing.JComboBox();
        programComboBox = new javax.swing.JComboBox();
        backButton = new javax.swing.JButton();
        dateOfIsseComboBox = new javax.swing.JComboBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        dateOfIssueList = new javax.swing.JList();
        batchComboBox = new javax.swing.JComboBox();
        shiftTextField = new javax.swing.JTextField();
        groupTextField = new javax.swing.JTextField();
        studentIdTextField = new javax.swing.JTextField();
        nameTextField = new javax.swing.JTextField();
        fatherNameTextField = new javax.swing.JTextField();
        surnameTextField = new javax.swing.JTextField();
        rollNoComboBox = new javax.swing.JComboBox();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();

        setMinimumSize(new java.awt.Dimension(1600, 1600));
        getContentPane().setLayout(null);

        jLabel46.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel46.setText("VOLUME EDITION");
        getContentPane().add(jLabel46);
        jLabel46.setBounds(590, 570, 130, 60);

        jLabel47.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel47.setText("YEAR OF PUBLISH");
        getContentPane().add(jLabel47);
        jLabel47.setBounds(590, 640, 130, 60);

        facultyId2ComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        facultyId2ComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                facultyId2ComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(facultyId2ComboBox);
        facultyId2ComboBox.setBounds(740, 120, 280, 60);

        department2ComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        department2ComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                department2ComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(department2ComboBox);
        department2ComboBox.setBounds(740, 200, 280, 60);

        bookTitleComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        bookTitleComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookTitleComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(bookTitleComboBox);
        bookTitleComboBox.setBounds(740, 280, 280, 60);

        bookIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookIdTextField);
        bookIdTextField.setBounds(740, 430, 110, 60);

        authorEditorTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(authorEditorTextField);
        authorEditorTextField.setBounds(740, 500, 270, 60);

        volumeEditionTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(volumeEditionTextField);
        volumeEditionTextField.setBounds(740, 570, 110, 60);

        yearOfPublishTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(yearOfPublishTextField);
        yearOfPublishTextField.setBounds(740, 640, 110, 60);

        jLabel48.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel48.setText("BOOK ISSUE");
        getContentPane().add(jLabel48);
        jLabel48.setBounds(1120, 0, 702, 30);

        jLabel49.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel49.setText("BOOK ISSUE ID");
        getContentPane().add(jLabel49);
        jLabel49.setBounds(1060, 120, 110, 50);

        jLabel50.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel50.setText("DATE OF ISSUED");
        getContentPane().add(jLabel50);
        jLabel50.setBounds(1050, 190, 120, 60);

        jLabel51.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel51.setText("DATE OF RETURN");
        getContentPane().add(jLabel51);
        jLabel51.setBounds(1050, 260, 130, 60);

        jLabel52.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel52.setText("FINE");
        getContentPane().add(jLabel52);
        jLabel52.setBounds(1290, 260, 70, 60);

        jLabel53.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel53.setText("REMARKS");
        getContentPane().add(jLabel53);
        jLabel53.setBounds(1140, 330, 80, 60);

        jLabel28.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel28.setText("STUDENT IN FORMATION");
        getContentPane().add(jLabel28);
        jLabel28.setBounds(7, 6, 460, 40);

        jLabel54.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel54.setText("DATE OF ISSUE");
        getContentPane().add(jLabel54);
        jLabel54.setBounds(1560, 220, 140, 30);

        jLabel29.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel29.setText("FACULTY");
        getContentPane().add(jLabel29);
        jLabel29.setBounds(50, 130, 80, 60);

        jLabel30.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel30.setText("DEPARTMENT");
        getContentPane().add(jLabel30);
        jLabel30.setBounds(10, 210, 120, 60);

        jLabel31.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel31.setText("PROGRAM");
        getContentPane().add(jLabel31);
        jLabel31.setBounds(40, 280, 90, 60);

        jLabel32.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel32.setText("BATCH YEAR");
        getContentPane().add(jLabel32);
        jLabel32.setBounds(10, 380, 120, 60);

        bookIssueIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookIssueIdTextField);
        bookIssueIdTextField.setBounds(1190, 120, 90, 60);

        dateOfIssuedTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        dateOfIssuedTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateOfIssuedTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(dateOfIssuedTextField);
        dateOfIssuedTextField.setBounds(1190, 190, 90, 60);

        dateOfReturnTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(dateOfReturnTextField);
        dateOfReturnTextField.setBounds(1190, 260, 90, 60);

        fineTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        fineTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fineTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(fineTextField);
        fineTextField.setBounds(1370, 260, 110, 60);

        jLabel33.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel33.setText("SHIFT");
        getContentPane().add(jLabel33);
        jLabel33.setBounds(270, 340, 80, 40);

        remarksTextArea.setColumns(20);
        remarksTextArea.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        remarksTextArea.setRows(5);
        jScrollPane5.setViewportView(remarksTextArea);

        getContentPane().add(jScrollPane5);
        jScrollPane5.setBounds(1110, 380, 420, 200);

        jLabel34.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel34.setText("GROUP");
        getContentPane().add(jLabel34);
        jLabel34.setBounds(390, 340, 80, 40);

        jLabel35.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel35.setText("STUDENT ID");
        getContentPane().add(jLabel35);
        jLabel35.setBounds(0, 480, 110, 60);

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("ADD");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(1110, 590, 100, 60);

        jLabel36.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel36.setText("ROLL NO");
        getContentPane().add(jLabel36);
        jLabel36.setBounds(300, 440, 120, 40);

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("UPDATE");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(1220, 590, 100, 60);

        jLabel37.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel37.setText("NAME");
        getContentPane().add(jLabel37);
        jLabel37.setBounds(-10, 560, 120, 60);

        delateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        delateButton.setText("DELETE");
        delateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(delateButton);
        delateButton.setBounds(1330, 590, 90, 60);

        jLabel38.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel38.setText("FATHER NAME");
        getContentPane().add(jLabel38);
        jLabel38.setBounds(0, 650, 120, 60);

        clearButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(1430, 590, 100, 60);

        jLabel39.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel39.setText("SURNAME");
        getContentPane().add(jLabel39);
        jLabel39.setBounds(0, 720, 120, 60);

        facultyIdComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        facultyIdComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                facultyIdComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(facultyIdComboBox);
        facultyIdComboBox.setBounds(140, 130, 340, 60);

        departmentComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        departmentComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                departmentComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(departmentComboBox);
        departmentComboBox.setBounds(140, 210, 340, 60);

        programComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        programComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                programComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(programComboBox);
        programComboBox.setBounds(140, 280, 340, 60);

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("BACK");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        getContentPane().add(backButton);
        backButton.setBounds(1580, 590, 100, 60);

        dateOfIsseComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        dateOfIsseComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "book+std", "student", "book" }));
        dateOfIsseComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateOfIsseComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(dateOfIsseComboBox);
        dateOfIsseComboBox.setBounds(1560, 150, 135, 44);

        dateOfIssueList.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        dateOfIssueList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                dateOfIssueListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(dateOfIssueList);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(1560, 270, 140, 310);

        batchComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        batchComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batchComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(batchComboBox);
        batchComboBox.setBounds(140, 380, 110, 60);

        shiftTextField.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        shiftTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                shiftTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(shiftTextField);
        shiftTextField.setBounds(260, 380, 110, 60);

        groupTextField.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        getContentPane().add(groupTextField);
        groupTextField.setBounds(380, 380, 100, 60);

        studentIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(studentIdTextField);
        studentIdTextField.setBounds(140, 480, 110, 60);

        nameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        nameTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(nameTextField);
        nameTextField.setBounds(140, 560, 350, 60);

        fatherNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(fatherNameTextField);
        fatherNameTextField.setBounds(140, 650, 350, 60);

        surnameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(surnameTextField);
        surnameTextField.setBounds(140, 730, 350, 60);

        rollNoComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        rollNoComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rollNoComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(rollNoComboBox);
        rollNoComboBox.setBounds(300, 480, 170, 60);

        jLabel40.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel40.setText("BOOK INFORMATION");
        getContentPane().add(jLabel40);
        jLabel40.setBounds(560, 0, 481, 40);

        jLabel41.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel41.setText("FACULTY");
        getContentPane().add(jLabel41);
        jLabel41.setBounds(650, 120, 80, 60);

        jLabel42.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel42.setText("DEPARTMENT");
        getContentPane().add(jLabel42);
        jLabel42.setBounds(630, 200, 100, 60);

        jLabel43.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel43.setText("BOOK TITLE");
        getContentPane().add(jLabel43);
        jLabel43.setBounds(640, 280, 90, 60);

        jLabel44.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel44.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel44.setText("BOOK ID");
        getContentPane().add(jLabel44);
        jLabel44.setBounds(650, 430, 70, 60);

        jLabel45.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel45.setText("AUTHOR /  EDITOR");
        getContentPane().add(jLabel45);
        jLabel45.setBounds(580, 500, 140, 50);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void facultyId2ComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_facultyId2ComboBoxActionPerformed
        // TODO add your handling code here:

        getDepartment2();
    }//GEN-LAST:event_facultyId2ComboBoxActionPerformed

    private void department2ComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_department2ComboBoxActionPerformed
        // TODO add your handling code here:
        getBooks();

    }//GEN-LAST:event_department2ComboBoxActionPerformed

    private void bookTitleComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookTitleComboBoxActionPerformed
        // TODO add your handling code here:

        BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
      

        if(bean==null)return;

        try{
            //
            bookIdTextField.setText(""+bean.getBookId());
            authorEditorTextField.setText(bean.getAuthorEditor());
            volumeEditionTextField.setText(bean.getVolumeEditor());
            yearOfPublishTextField.setText(bean.getYearOfPublish());
            //
            //  getBooksIssued();

//            Vector v=DatabaseManager.getBooksIssued(bean.getBookId());
//            dateOfIssueList.setListData(v);
                    
           // getBooksIssued();
           getBookIsse();

        }catch(Exception e){JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); e.printStackTrace();}

    }//GEN-LAST:event_bookTitleComboBoxActionPerformed

    private void dateOfIssuedTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateOfIssuedTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateOfIssuedTextFieldActionPerformed

    private void fineTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fineTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fineTextFieldActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed

        BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
        StudentBean stdBean=(StudentBean)rollNoComboBox.getSelectedItem();
        
        

        if(bean==null || stdBean==null)return;

       // String fine=fineTextField.getText();
        int fine=Integer.parseInt(fineTextField.getText());
        
       
        
        String dateOfIssued=this.dateOfIssuedTextField.getText();
        String dateOfReturn =this.dateOfReturnTextField.getText();
        String remarks=this.remarksTextArea.getText();

        try{
            int rows=Database.database().addBookIssue(bean.getBookId(),stdBean.getStdId(),dateOfIssued,dateOfReturn,fine,remarks);

            if(rows>=1){

                JOptionPane.showMessageDialog(this,rows+" Resords Insert");

              
                getBookIsse();
                clear();

            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this," Error : "+e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_addButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        // TODO add your handling code here:

        updateRecord();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void delateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delateButtonActionPerformed
        // TODO add your handling code here:

        deleteRecord();
    }//GEN-LAST:event_delateButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        // TODO add your handling code here:
        clear();

    }//GEN-LAST:event_clearButtonActionPerformed

    private void facultyIdComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_facultyIdComboBoxActionPerformed
        // TODO add your handling code here:
        getDepartment();
    }//GEN-LAST:event_facultyIdComboBoxActionPerformed

    private void departmentComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_departmentComboBoxActionPerformed
        // TODO add your handling code here:
        getProgram();
    }//GEN-LAST:event_departmentComboBoxActionPerformed

    private void programComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_programComboBoxActionPerformed
        // TODO add your handling code here:
        getBatch();
    }//GEN-LAST:event_programComboBoxActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        // TODO add your handling code here:

        hide();
    }//GEN-LAST:event_backButtonActionPerformed

    private void dateOfIsseComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateOfIsseComboBoxActionPerformed
        // TODO add your handling code here:

      

    }//GEN-LAST:event_dateOfIsseComboBoxActionPerformed

    private void dateOfIssueListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_dateOfIssueListValueChanged
        // TODO add your handling code here:

        BookIssueBean bean=(BookIssueBean)dateOfIssueList.getSelectedValue();

        if(bean==null)return;

        bookIssueIdTextField.setText(""+bean.getBookIssueId());
     
            java.text.SimpleDateFormat f=new java.text.SimpleDateFormat("dd-MMM-yyyy");
            
            String d="";
            if(bean.getDateOfIssued()!=null)
                d=f.format(bean.getDateOfIssued());
        
        dateOfIssuedTextField.setText(d);
        
        dateOfReturnTextField.setText(bean.getDateOfReturn());
       // int fine=Integer.parseInt(bean.getFine());

        fineTextField.setText(""+bean.getFine());
        remarksTextArea.setText(bean.getRemarks());

    }//GEN-LAST:event_dateOfIssueListValueChanged

    private void batchComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batchComboBoxActionPerformed
        // TODO add your handling code here:
        getStudent();
    }//GEN-LAST:event_batchComboBoxActionPerformed

    private void shiftTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_shiftTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_shiftTextFieldActionPerformed

    private void nameTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameTextFieldActionPerformed

    private void rollNoComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rollNoComboBoxActionPerformed
        // TODO add your handling code here:

        StudentBean bean=(StudentBean)rollNoComboBox.getSelectedItem();

        if(bean==null)return;

        studentIdTextField.setText(""+bean.getStdId());
        nameTextField.setText(bean.getStdName());
        fatherNameTextField.setText(bean.getFName());
        surnameTextField.setText(bean.getSurName());

    }//GEN-LAST:event_rollNoComboBoxActionPerformed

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
            java.util.logging.Logger.getLogger(TestFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TestFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TestFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TestFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TestFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JTextField authorEditorTextField;
    private javax.swing.JButton backButton;
    private javax.swing.JComboBox batchComboBox;
    private javax.swing.JTextField bookIdTextField;
    private javax.swing.JTextField bookIssueIdTextField;
    private javax.swing.JComboBox bookTitleComboBox;
    private javax.swing.JButton clearButton;
    private javax.swing.JComboBox dateOfIsseComboBox;
    private javax.swing.JList dateOfIssueList;
    private javax.swing.JTextField dateOfIssuedTextField;
    private javax.swing.JTextField dateOfReturnTextField;
    private javax.swing.JButton delateButton;
    private javax.swing.JComboBox department2ComboBox;
    private javax.swing.JComboBox departmentComboBox;
    private javax.swing.JComboBox facultyId2ComboBox;
    private javax.swing.JComboBox facultyIdComboBox;
    private javax.swing.JTextField fatherNameTextField;
    private javax.swing.JTextField fineTextField;
    private javax.swing.JTextField groupTextField;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTextField nameTextField;
    private javax.swing.JComboBox programComboBox;
    private javax.swing.JTextArea remarksTextArea;
    private javax.swing.JComboBox rollNoComboBox;
    private javax.swing.JTextField shiftTextField;
    private javax.swing.JTextField studentIdTextField;
    private javax.swing.JTextField surnameTextField;
    private javax.swing.JButton updateButton;
    private javax.swing.JTextField volumeEditionTextField;
    private javax.swing.JTextField yearOfPublishTextField;
    // End of variables declaration//GEN-END:variables
}
