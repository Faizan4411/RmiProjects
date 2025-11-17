import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.io.*;


class Tictacteo implements ActionListener{
	
	Frame frame=new Frame("Server");
	
	MenuBar bar=new MenuBar();
	
	Menu filemenu=new Menu("File");
	
	MenuItem newItem=new MenuItem("New");
	
	PrintStream out;
	DataInputStream in;
	
	
	Button button1=new Button();
	Button button2=new Button();
	Button button3=new Button();
	Button button4=new Button();
	Button button5=new Button();
	Button button6=new Button();
	Button button7=new Button();
	Button button8=new Button();
	Button button9=new Button();

		
	Font f=new Font("arial",Font.BOLD,200);
	
	
	Tictacteo(){
		
		try{
			
			ServerSocket server=new ServerSocket(9090);

			System.out.println(" Server Starting...");

			Socket socket=server.accept();
			System.out.println("cliet connected...");

			in=new DataInputStream(socket.getInputStream());
			out=new PrintStream(socket.getOutputStream());
				
			MessageReceiverThread t=new MessageReceiverThread(in);
			t.start();
			
			

			
			
		}catch(Exception e){}
		
		
		
		frame.setLayout(null);
		frame.setBounds(0,0,617,658);
		
		frame.setMenuBar(bar);
		bar.add(filemenu);
		filemenu.add(newItem);
		newItem.addActionListener(this);
		
		button1.setBounds(10,50,200,200);
		button2.setBounds(210,50,200,200);
		button3.setBounds(410,50,200,200);
		
		button4.setBounds(10,250,200,200);
		button5.setBounds(210,250,200,200);
		button6.setBounds(410,250,200,200);
		
		button7.setBounds(10,450,200,200);
		button8.setBounds(210,450,200,200);
		button9.setBounds(410,450,200,200);
		
		button1.addActionListener(this);
		button2.addActionListener(this);
		button3.addActionListener(this);
		button4.addActionListener(this);
		button5.addActionListener(this);
		button6.addActionListener(this);
		button7.addActionListener(this);
		button8.addActionListener(this);
		button9.addActionListener(this);
		
		
		frame.add(button1);
		frame.add(button2);
		frame.add(button3);
		frame.add(button4);
		frame.add(button5);
		frame.add(button6);
		frame.add(button7);
		frame.add(button8);
		frame.add(button9);
		
		button1.setFont(f);
		button2.setFont(f);
		button3.setFont(f);
		button4.setFont(f);
		button5.setFont(f);
		button6.setFont(f);
		button7.setFont(f);
		button8.setFont(f);
		button9.setFont(f);
			
		frame.show();
	}// end Constructor Tictacteo()
	
	
	
	class MessageReceiverThread extends Thread{
			
			DataInputStream in;
			
			MessageReceiverThread(DataInputStream in){
				this.in=in;
				
			}
		
			public void run(){
				
				try{
					while(true){
						buttonEnibled();
						String art=in.readLine();
						System.out.println("Testing : "+art);
						if(art.equals("1") && button1.getLabel().equals("")){
							
							button1.setLabel("X");
							button1.setBackground(Color.red);
							button1.setEnabled(false);	
						}else{
							if(art.equals("2") && button2.getLabel().equals("")){
								button2.setLabel("X");
								button2.setBackground(Color.red);
								button2.setEnabled(false);	
							}else{
								if(art.equals("3") && button3.getLabel().equals("")){
									button3.setLabel("X");
									button3.setBackground(Color.red);
									button3.setEnabled(false);	
									
								}else{
									if(art.equals("4") && button4.getLabel().equals("")){
										button4.setLabel("X");
										button4.setBackground(Color.red);
										button4.setEnabled(false);	
										
									}else{
										if(art.equals("5") && button5.getLabel().equals("")){
											button5.setLabel("X");
											button5.setBackground(Color.red);
											button5.setEnabled(false);	
										}else{
											if(art.equals("6") && button6.getLabel().equals("")){
												button6.setLabel("X");
												button6.setBackground(Color.red);
												button6.setEnabled(false);
												
											}else{
												if(art.equals("7") && button7.getLabel().equals("")){
													button7.setLabel("X");
													button7.setBackground(Color.red);
													button7.setEnabled(false);
													
												}else{
													if(art.equals("8") && button8.getLabel().equals("")){
														button8.setLabel("X");
														button8.setBackground(Color.red);
														button8.setEnabled(false);
													}else{
														if(art.equals("9") && button9.getLabel().equals("")){
															button9.setLabel("X");
															button9.setBackground(Color.red);
															button9.setEnabled(false);
														}
													}
												}
											}
										}
										
									}
								}
							}
							
						}
						
						if(button1.getLabel().equals("X") && button2.getLabel().equals("X") && button3.getLabel().equals("X") ||
						   button4.getLabel().equals("X") && button5.getLabel().equals("X") && button6.getLabel().equals("X") ||
						   button7.getLabel().equals("X") && button8.getLabel().equals("X") && button9.getLabel().equals("X") ||
						   button1.getLabel().equals("X") && button4.getLabel().equals("X") && button7.getLabel().equals("X") ||
						   button2.getLabel().equals("X") && button5.getLabel().equals("X") && button8.getLabel().equals("X") ||
						   button3.getLabel().equals("X") && button6.getLabel().equals("X") && button9.getLabel().equals("X") ||
						   button1.getLabel().equals("X") && button5.getLabel().equals("X") && button9.getLabel().equals("X") ||
						   button3.getLabel().equals("X") && button5.getLabel().equals("X") && button7.getLabel().equals("X")
						){
							javax.swing.JOptionPane.showMessageDialog(null," X win the Game ");
							reStart();
							
							
						}
						gameDraw();
					}// end while Loop
					
					
					
				
				}catch(Exception ex){
					ex.printStackTrace();
					javax.swing.JOptionPane.showMessageDialog(frame,"Disconnected. "+ex.getMessage());
					System.exit(0);
				}
		
			}// end run Method
		}// end Thread Class
	
	
	
	
	
	
	
	int i=0;
	boolean b=false;
	int conditions=1;
	public void actionPerformed(ActionEvent e){

		
		if(newItem==e.getSource()){
			
			button1.setEnabled(true);
			button2.setEnabled(true);
			button3.setEnabled(true);
			button4.setEnabled(true);
			button5.setEnabled(true);
			button6.setEnabled(true);
			button7.setEnabled(true);
			button8.setEnabled(true);
			button9.setEnabled(true);
			
			button1.setLabel("");
			button2.setLabel("");
			button3.setLabel("");
			button4.setLabel("");
			button5.setLabel("");
			button6.setLabel("");
			button7.setLabel("");
			button8.setLabel("");
			button9.setLabel("");
			
			button1.setBackground(Color.white);
			button2.setBackground(Color.white);
			button3.setBackground(Color.white);
			button4.setBackground(Color.white);
			button5.setBackground(Color.white);
			button6.setBackground(Color.white);
			button7.setBackground(Color.white);
			button8.setBackground(Color.white);
			button9.setBackground(Color.white);
			buttonEnibled();
			
		}// end newItem
		
	
		if(button1==e.getSource()){
			
			if(button1.getLabel().equals("")){
				button1.setLabel("O");
				button1.setBackground(Color.blue);
				button1.setEnabled(false);
				out.println("1");
			}
		}else{
			if(button2==e.getSource()){
				if(button2.getLabel().equals("")){
					button2.setLabel("O");
					button2.setBackground(Color.blue);
					button2.setEnabled(false);
					out.println("2");
				}
			
			}else{
				if(button3==e.getSource()){
					if(button3.getLabel().equals("")){
						button3.setLabel("O");
						button3.setBackground(Color.blue);
						button3.setEnabled(false);
						out.println("3");
					}
				}else{
					if(button4==e.getSource()){
						if(button4.getLabel().equals("")){
							button4.setLabel("O");
							button4.setBackground(Color.blue);
							button4.setEnabled(false);
							out.println("4");
						}
					}else{
						if(button5==e.getSource()){
							if(button5.getLabel().equals("")){
								button5.setLabel("O");
								button5.setBackground(Color.blue);
								button5.setEnabled(false);
								out.println("5");
							}	
						}else{
							if(button6==e.getSource()){
								if(button6.getLabel().equals("")){
									button6.setLabel("O");
									button6.setBackground(Color.blue);
									button6.setEnabled(false);
									out.println("6");
								}	
							}else{
								if(button7==e.getSource()){
									if(button7.getLabel().equals("")){
										button7.setLabel("O");
										button7.setBackground(Color.blue);
										button7.setEnabled(false);
										out.println("7");
									}	
								}else{
									if(button8==e.getSource()){
										if(button8.getLabel().equals("")){
											button8.setLabel("O");
											button8.setBackground(Color.blue);
											button8.setEnabled(false);
											out.println("8");
										}	
									}else{
										if(button9==e.getSource()){
											if(button9.getLabel().equals("")){
												button9.setLabel("O");
												button9.setBackground(Color.blue);
												button9.setEnabled(false);
												out.println("9");
											}	
										}
									}
								}
							}
						}
					}
				}
			}
		}
		
		if(button1.getLabel().equals("O") && button2.getLabel().equals("O") && button3.getLabel().equals("O") ||
		   button4.getLabel().equals("O") && button5.getLabel().equals("O") && button6.getLabel().equals("O") ||
		   button7.getLabel().equals("O") && button8.getLabel().equals("O") && button9.getLabel().equals("O") ||
		   button1.getLabel().equals("O") && button4.getLabel().equals("O") && button7.getLabel().equals("O") ||
		   button2.getLabel().equals("O") && button5.getLabel().equals("O") && button8.getLabel().equals("O") ||
		   button3.getLabel().equals("O") && button6.getLabel().equals("O") && button9.getLabel().equals("O") ||
		   button1.getLabel().equals("O") && button5.getLabel().equals("O") && button9.getLabel().equals("O") ||
		   button3.getLabel().equals("O") && button5.getLabel().equals("O") && button7.getLabel().equals("O")
		){
			javax.swing.JOptionPane.showMessageDialog(null," O win the Game ");
			reStart();
		}
	
		gameDraw();
		buttonDisbled();
	}// end actionPerformed
	
	void gameDraw(){
		
		if((button1.getLabel().equals("") && 
			button2.getLabel().equals("") &&
			button3.getLabel().equals("") &&
			button4.getLabel().equals("") &&
			button5.getLabel().equals("") &&
			button6.getLabel().equals("") &&
			button7.getLabel().equals("") &&
			button8.getLabel().equals("") &&
			button9.getLabel().equals(""))){
			buttonEnibled();
			
			button1.setLabel("");
			button2.setLabel("");
			button3.setLabel("");
			button4.setLabel("");
			button5.setLabel("");
			button6.setLabel("");
			button7.setLabel("");
			button8.setLabel("");
			button9.setLabel("");
			
		}
		
		
	}
	
	void reStart(){
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		button5.setEnabled(true);
		button6.setEnabled(true);
		button7.setEnabled(true);
		button8.setEnabled(true);
		button9.setEnabled(true);
		
		button1.setLabel("");
		button2.setLabel("");
		button3.setLabel("");
		button4.setLabel("");
		button5.setLabel("");
		button6.setLabel("");
		button7.setLabel("");
		button8.setLabel("");
		button9.setLabel("");
		
		button1.setBackground(Color.white);
		button2.setBackground(Color.white);
		button3.setBackground(Color.white);
		button4.setBackground(Color.white);
		button5.setBackground(Color.white);
		button6.setBackground(Color.white);
		button7.setBackground(Color.white);
		button8.setBackground(Color.white);
		button9.setBackground(Color.white);
	
	}
	
	
	void buttonDisbled(){
		button1.setEnabled(false);
		button2.setEnabled(false);
		button3.setEnabled(false);
		button4.setEnabled(false);
		button5.setEnabled(false);
		button6.setEnabled(false);
		button7.setEnabled(false);
		button8.setEnabled(false);
		button9.setEnabled(false);
	}
	
	void buttonEnibled(){
		if(button1.getLabel().equals("")){button1.setEnabled(true);}
		if(button2.getLabel().equals("")){button2.setEnabled(true);}
		if(button3.getLabel().equals("")){button3.setEnabled(true);}
		if(button4.getLabel().equals("")){button4.setEnabled(true);}
		if(button5.getLabel().equals("")){button5.setEnabled(true);}
		if(button6.getLabel().equals("")){button6.setEnabled(true);}
		if(button7.getLabel().equals("")){button7.setEnabled(true);}
		if(button8.getLabel().equals("")){button8.setEnabled(true);}
		if(button9.getLabel().equals("")){button9.setEnabled(true);}
	}
	
	
	public static void main(String arg[]){
		Tictacteo ob=new Tictacteo();
	}// end Mein Method
}// end main Class