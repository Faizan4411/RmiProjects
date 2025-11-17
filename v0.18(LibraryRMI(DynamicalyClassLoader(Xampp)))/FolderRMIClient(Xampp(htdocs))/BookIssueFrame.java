/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templa
 * and open the template in the editor.
 */


import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author Faizan Hussain
 */
public class BookIssueFrame extends javax.swing.JFrame {

    /**
     * Creates new form TestFrame
     */
    public BookIssueFrame() {
        initComponents();
        getFaculty();
       getFaculty2();
       
       setBounds(500,200,850,700);
       
     
       
     
       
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
    
    private void getBooksIssued(){
    
        
            BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
            StudentBean stdBean=(StudentBean)rollNoComboBox.getSelectedItem();
        
        if(bean==null)return;
        
      
        
       try{
            
            
        
            Vector v=Database.database().getBookIssue(bean.getBookId());
            dateOfIssueList.setListData(v);
            
        
        }catch(Exception e){JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); e.printStackTrace();}
        
        
        
        
    
    }
    
    
    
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
        
          //    String fine=fineTextField.getText();
            int fine=Integer.parseInt(fineTextField.getText());
            String dateOfIssued=this.dateOfIssuedTextField.getText();
            String dateOfReturn =this.dateOfReturnTextField.getText();
            String remarks=this.remarksTextArea.getText();
         
        
       try{
       
           int rows=Database.database().updateBookIssue(bean.getBookIssueId(), dateOfIssued, dateOfReturn, fine, remarks);
           
           if(rows>=1){
           
               JOptionPane.showMessageDialog(this,rows+" Update Record");
               clear();
               getBooks();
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
              getBooks();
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

        jScrollPane4 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        facultyIdComboBox = new javax.swing.JComboBox();
        departmentComboBox = new javax.swing.JComboBox();
        programComboBox = new javax.swing.JComboBox();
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
        jLabel54 = new javax.swing.JLabel();
        bookIssueIdTextField = new javax.swing.JTextField();
        dateOfIssuedTextField = new javax.swing.JTextField();
        dateOfReturnTextField = new javax.swing.JTextField();
        fineTextField = new javax.swing.JTextField();
        jScrollPane5 = new javax.swing.JScrollPane();
        remarksTextArea = new javax.swing.JTextArea();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        delateButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        dateOfIsseComboBox = new javax.swing.JComboBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        dateOfIssueList = new javax.swing.JList();

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel28.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel28.setText("STUDENT IN FORMATION");
        jPanel2.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 6, 460, 40));

        jLabel29.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel29.setText("FACULTY");
        jPanel2.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 96, 80, 40));

        jLabel30.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel30.setText("DEPARTMENT");
        jPanel2.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 120, 40));

        jLabel31.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel31.setText("PROGRAM");
        jPanel2.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 200, 90, 40));

        jLabel32.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel32.setText("BATCH YEAR");
        jPanel2.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 110, 40));

        jLabel33.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel33.setText("SHIFT");
        jPanel2.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 250, 80, 40));

        jLabel34.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel34.setText("GROUP");
        jPanel2.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 250, 80, 40));

        jLabel35.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel35.setText("STUDENT ID");
        jPanel2.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 110, 40));

        jLabel36.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel36.setText("ROLL NO");
        jPanel2.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 340, 120, 40));

        jLabel37.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel37.setText("NAME");
        jPanel2.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 120, 40));

        jLabel38.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel38.setText("FATHER NAME");
        jPanel2.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 490, 120, 40));

        jLabel39.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel39.setText("SURNAME");
        jPanel2.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 540, 120, 40));

        facultyIdComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        facultyIdComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                facultyIdComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(facultyIdComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(147, 96, 340, 40));

        departmentComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        departmentComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                departmentComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(departmentComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 150, 340, 40));

        programComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        programComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                programComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(programComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 200, 340, 40));

        batchComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        batchComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batchComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(batchComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 290, 110, 40));

        shiftTextField.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        shiftTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                shiftTextFieldActionPerformed(evt);
            }
        });
        jPanel2.add(shiftTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 290, 110, 40));

        groupTextField.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jPanel2.add(groupTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, 100, 40));

        studentIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(studentIdTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 380, 110, 40));

        nameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        nameTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameTextFieldActionPerformed(evt);
            }
        });
        jPanel2.add(nameTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 350, 40));

        fatherNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(fatherNameTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 490, 350, 40));

        surnameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(surnameTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 540, 350, 40));

        rollNoComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        rollNoComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rollNoComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(rollNoComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 380, 170, 40));

        jLabel40.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel40.setText("BOOK INFORMATION");
        jPanel2.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(822, 0, 610, 40));

        jLabel41.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel41.setText("FACULTY");
        jPanel2.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 110, 80, 40));

        jLabel42.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel42.setText("DEPARTMENT");
        jPanel2.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 160, 100, 40));

        jLabel43.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel43.setText("BOOK TITLE");
        jPanel2.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(902, 210, 90, 40));

        jLabel44.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel44.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel44.setText("BOOK ID");
        jPanel2.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 280, 70, 40));

        jLabel45.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel45.setText("AUTHOR /  EDITOR");
        jPanel2.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 330, 140, 30));

        jLabel46.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel46.setText("VOLUME EDITION");
        jPanel2.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 380, 130, 40));

        jLabel47.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel47.setText("YEAR OF PUBLISH");
        jPanel2.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 430, 130, 40));

        facultyId2ComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        facultyId2ComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                facultyId2ComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(facultyId2ComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 110, 280, 40));

        department2ComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        department2ComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                department2ComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(department2ComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 160, 280, 40));

        bookTitleComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        bookTitleComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookTitleComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(bookTitleComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 210, 280, 40));

        bookIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(bookIdTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 280, 110, 40));

        authorEditorTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(authorEditorTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 330, 270, 40));

        volumeEditionTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(volumeEditionTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 380, 110, 40));

        yearOfPublishTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(yearOfPublishTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 430, 110, 40));

        jLabel48.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel48.setText("BOOK ISSUE");
        jPanel2.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(1672, 0, 702, 30));

        jLabel49.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel49.setText("BOOK ISSUE ID");
        jPanel2.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(1680, 170, 110, 30));

        jLabel50.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel50.setText("DATE OF ISSUED");
        jPanel2.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(1690, 210, 120, 40));

        jLabel51.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel51.setText("DATE OF RETURN");
        jPanel2.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(1680, 260, 130, 40));

        jLabel52.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel52.setText("FINE");
        jPanel2.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(1920, 260, 70, 40));

        jLabel53.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel53.setText("REMARKS");
        jPanel2.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(1730, 320, 80, 30));

        jLabel54.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel54.setText("DATE OF ISSUE");
        jPanel2.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(2190, 230, 140, 30));

        bookIssueIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(bookIssueIdTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1820, 160, 90, 40));

        dateOfIssuedTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        dateOfIssuedTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateOfIssuedTextFieldActionPerformed(evt);
            }
        });
        jPanel2.add(dateOfIssuedTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1820, 210, 90, 40));

        dateOfReturnTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jPanel2.add(dateOfReturnTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1820, 260, 90, 40));

        fineTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        fineTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fineTextFieldActionPerformed(evt);
            }
        });
        jPanel2.add(fineTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(2000, 260, 110, 40));

        remarksTextArea.setColumns(20);
        remarksTextArea.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        remarksTextArea.setRows(5);
        jScrollPane5.setViewportView(remarksTextArea);

        jPanel2.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1740, 350, 420, 140));

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("ADD");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        jPanel2.add(addButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1740, 500, 100, 50));

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("UPDATE");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        jPanel2.add(updateButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1850, 500, 100, 50));

        delateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        delateButton.setText("DELETE");
        delateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delateButtonActionPerformed(evt);
            }
        });
        jPanel2.add(delateButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1960, 500, 90, 50));

        clearButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        jPanel2.add(clearButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(2060, 500, 100, 50));

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("BACK");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        jPanel2.add(backButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(2210, 500, 100, 50));

        dateOfIsseComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        dateOfIsseComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "book+std", "student", "book" }));
        dateOfIsseComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateOfIsseComboBoxActionPerformed(evt);
            }
        });
        jPanel2.add(dateOfIsseComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(2190, 160, 135, 44));

        dateOfIssueList.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        dateOfIssueList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                dateOfIssueListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(dateOfIssueList);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(2190, 270, 140, 216));

        jScrollPane4.setViewportView(jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 708, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    private void batchComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batchComboBoxActionPerformed
        // TODO add your handling code here:
        getStudent();
    }//GEN-LAST:event_batchComboBoxActionPerformed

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

    private void dateOfIssuedTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateOfIssuedTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateOfIssuedTextFieldActionPerformed

    private void fineTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fineTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fineTextFieldActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        // TODO add your handling code here:
        
        hide();
    }//GEN-LAST:event_backButtonActionPerformed

    private void shiftTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_shiftTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_shiftTextFieldActionPerformed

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
        
            Vector v=Database.database().getBookIssue(bean.getBookId());
            dateOfIssueList.setListData(v);
            
        
        }catch(Exception e){JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); e.printStackTrace();}
        
     
        
        
    }//GEN-LAST:event_bookTitleComboBoxActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed

          
        BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
        StudentBean stdBean=(StudentBean)rollNoComboBox.getSelectedItem();
        
        if(bean==null || stdBean==null)return;
        
      //  int fine=Integer.parseInt(fineTextField.getText());
            
            String fine=fineTextField.getText();
          String dateOfIssued=this.dateOfIssuedTextField.getText();
          String dateOfReturn =this.dateOfReturnTextField.getText();
        String remarks=this.remarksTextArea.getText();
        
        try{            
       //     int rows=DatabaseManager.addBookIssue(bean.getBookId(),stdBean.getStdId(),dateOfIssued,dateOfReturn,fine,remarks);
            
//            if(rows>=1){
//                
//                JOptionPane.showMessageDialog(this,rows+" Resords Insert");
//            
//                //getBooks(); getBookIssue()
//                clear();
//                
//            
//            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this," Error : "+e.getMessage()); 
            e.printStackTrace();
        }
    }//GEN-LAST:event_addButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        // TODO add your handling code here:
        clear();
        
    }//GEN-LAST:event_clearButtonActionPerformed

    private void delateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delateButtonActionPerformed
        // TODO add your handling code here:
        
        deleteRecord();
    }//GEN-LAST:event_delateButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        // TODO add your handling code here:
        
        updateRecord();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void dateOfIsseComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateOfIsseComboBoxActionPerformed
        // TODO add your handling code here:
        
                
          //  BooksBean bean=(BooksBean)bookTitleComboBox.getSelectedItem();
         //   StudentBean stdBean=(StudentBean)rollNoComboBox.getSelectedItem();
        
//        if(bean==null)return;
//        
//      
//        
//       try{
//            
//            
//        
//            Vector v=DatabaseManager.getBooksIssued(bean.getBookId());
//            dateOfIsseComboBox.removeAllItems();
//            
//            for(int i=0; i<v.size(); i++){
//            
//                BookIssueBean bookbean=(BookIssueBean)v.elementAt(i);
//                 dateOfIsseComboBox.addItem(bookbean);
//                
//            }
//            
//        
//        }catch(Exception e){JOptionPane.showMessageDialog(null," Error: "+e.getMessage()); e.printStackTrace();}
        
        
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
        fineTextField.setText(""+bean.getFine());
        remarksTextArea.setText(bean.getRemarks());
        
    }//GEN-LAST:event_dateOfIssueListValueChanged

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
            java.util.logging.Logger.getLogger(BookIssueFrame.class


.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        





} catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class


.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        





} catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class


.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        





} catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class


.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookIssueFrame().setVisible(true);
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane4;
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
