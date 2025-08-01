package sms.common;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.border.LineBorder;

import sms.admin.AdminDashBoard;
import sms.counselor.CounselorDashBoard;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import java.awt.event.*;
public class LoginFrame extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtid;
	private JPasswordField txtpass;
	private JRadioButton rdadmin,rdcounselor;
	private JButton btnsubmit;
	private final ButtonGroup userRoleGroup = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginFrame() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(LoginFrame.class.getResource("/sms/image/login.png")));
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 518, 371);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(129, 155, 216));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 64), 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("ID");
		lblNewLabel.setForeground(new Color(0, 0, 128));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 17));
		lblNewLabel.setBounds(81, 58, 93, 29);
		contentPane.add(lblNewLabel);
		
		txtid = new JTextField();
		txtid.setToolTipText("Enter your ID");
		txtid.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		txtid.setBounds(234, 61, 130, 26);
		contentPane.add(txtid);
		txtid.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("PASSWORD");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 17));
		lblNewLabel_1.setBounds(81, 139, 93, 14);
		contentPane.add(lblNewLabel_1);
		
		txtpass = new JPasswordField();
		txtpass.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		txtpass.setBounds(234, 135, 130, 26);
		contentPane.add(txtpass);
		
		btnsubmit = new JButton("Submit");
		btnsubmit.addActionListener(this);//register the listener with button
		btnsubmit.addKeyListener(this);
		btnsubmit.setIcon(new ImageIcon(LoginFrame.class.getResource("/sms/image/submit.png")));
		btnsubmit.setFont(new Font("Times New Roman", Font.BOLD, 18));
		btnsubmit.setBounds(176, 249, 147, 29);
		contentPane.add(btnsubmit);
		
		rdadmin = new JRadioButton("Admin");
		userRoleGroup.add(rdadmin);
		rdadmin.setBounds(65, 194, 109, 23);
		contentPane.add(rdadmin);
		
		rdcounselor = new JRadioButton("Counselor");
		userRoleGroup.add(rdcounselor);
		rdcounselor.setBounds(289, 194, 109, 23);
		contentPane.add(rdcounselor);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		login();
	}
	public void login()
	{
		String id=txtid.getText().trim();//remove leading & trailing space from the string
		char [] pass=txtpass.getPassword();
		String password=String.valueOf(pass);
		String role="";
		if(rdadmin.isSelected())
			role=rdadmin.getText();
		if(rdcounselor.isSelected())
			role=rdcounselor.getText();
		//System.out.println(id+password+" role is "+role);
		//validation code for mandatory fields
		if(id.isEmpty()||password.isEmpty()|role.isEmpty())
			JOptionPane.showMessageDialog(this,"Data Required for Login");
		else {
			if(id.equalsIgnoreCase("Pragya") && password.equals("Lucknow") && role.equals("Admin"))
			{
				JOptionPane.showMessageDialog(this,"Hello Admin");
				AdminDashBoard admin=new AdminDashBoard();//creating the obj of admin frame
				admin.setVisible(true);
				this.dispose();//closing the current frame (Login)
			}
			else if(id.equalsIgnoreCase("Counselor") && password.equals("Lucknow") && role.equals("Counselor"))
			{
				JOptionPane.showMessageDialog(this,"Hello Counselor");
				CounselorDashBoard counselor=new  CounselorDashBoard();
				counselor.setVisible(true);
				this.dispose();//closing the current frame (Login)
			}
			else {
				JOptionPane.showMessageDialog(this,"Invalid Credentials","Login Error",JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int code=e.getKeyCode();//it will return the ASCII Code for the key
		System.out.println(code);
		if(code==10)//10 is Enter key ASCII value
			login();
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}