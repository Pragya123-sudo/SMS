package sms.counselor;

import java.awt.EventQueue;
import java.sql.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import java.awt.Frame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.border.LineBorder;

import sms.admin.AddCourse;
import sms.admin.UpdateCourse;
import sms.dbinfo.DBConnection;

import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.util.Date;
public class StudentEnrollment extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtcoursename;
	private JTextField txtname;
	private JTextField txtemail;
	private JTextField txtphone;
	private JTextField txtcity;
	private JTextArea textArea;
	private JButton btnNewButton;
	private JRadioButton rdmale,rdfemale; 
	private final ButtonGroup buttonGroup = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentEnrollment frame = new StudentEnrollment();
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
	public StudentEnrollment() {
		setTitle("Student Enrollnment");
		setIconImage(Toolkit.getDefaultToolkit().getImage(StudentEnrollment.class.getResource("/sms/image/open-enrollment.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);//to close the current frame
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(151, 151, 255));
		contentPane.setForeground(new Color(62, 62, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Course Name");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(61, 11, 92, 22);
		contentPane.add(lblNewLabel);
		
		txtcoursename = new JTextField();
		txtcoursename.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		txtcoursename.setBounds(233, 12, 120, 20);
		contentPane.add(txtcoursename);
		txtcoursename.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Student Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_1.setBounds(61, 46, 92, 14);
		contentPane.add(lblNewLabel_1);
		
		txtname = new JTextField();
		txtname.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		txtname.setBounds(233, 43, 120, 20);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Email");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_2.setBounds(61, 77, 53, 14);
		contentPane.add(lblNewLabel_2);
		
		txtemail = new JTextField();
		txtemail.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		txtemail.setBounds(233, 74, 172, 20);
		contentPane.add(txtemail);
		txtemail.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Phone");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_3.setBounds(61, 107, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		txtphone = new JTextField();
		txtphone.setBounds(232, 105, 121, 20);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("City");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_4.setBounds(61, 138, 46, 14);
		contentPane.add(lblNewLabel_4);
		
		txtcity = new JTextField();
		txtcity.setBounds(232, 136, 121, 20);
		contentPane.add(txtcity);
		txtcity.setColumns(10);
		
		rdmale = new JRadioButton("Male");
		buttonGroup.add(rdmale);
		rdmale.setFont(new Font("Times New Roman", Font.BOLD, 15));
		rdmale.setBounds(30, 159, 84, 23);
		contentPane.add(rdmale);
		
		rdfemale = new JRadioButton("Female");
		buttonGroup.add(rdfemale);
		rdfemale.setFont(new Font("Times New Roman", Font.BOLD, 15));
		rdfemale.setBounds(134, 159, 84, 23);
		contentPane.add(rdfemale);
		
		JLabel lblNewLabel_5 = new JLabel("Address");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_5.setBounds(61, 189, 73, 14);
		contentPane.add(lblNewLabel_5);
		
		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		textArea.setBounds(233, 185, 172, 36);
		contentPane.add(textArea);
		
		btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(this);
		btnNewButton.addKeyListener(this);
		btnNewButton.setIcon(new ImageIcon(StudentEnrollment.class.getResource("/sms/image/application.png")));
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btnNewButton.setBounds(153, 227, 120, 23);
		contentPane.add(btnNewButton);
	}
	public void create()
	{
		String cname=txtcoursename.getText().trim();
		String sname=txtname.getText().trim();
		String email=txtemail.getText().trim();
		String phone=txtphone.getText().trim();
		String city=txtcity.getText().trim();
		String address=textArea.getText().trim();
		String role="";
		if(rdmale.isSelected())
			role=rdmale.getText();
		if(rdfemale.isSelected())
			role=rdfemale.getText();
		Date date=new Date();
		System.out.println("Course name is "+cname+" Student name is "+sname+" email is "+email+
				" phone no. is "+phone+" city is "+city+" address is "+address);
		if(cname.isEmpty()||sname.isEmpty()||email.isEmpty()||phone.isEmpty()||address.isEmpty()||
				city.isEmpty()||role.isEmpty())
			JOptionPane.showMessageDialog(this,"Data Required for Login");
		else
		{
			Connection con=DBConnection.openConnection();//address of the sms_db
			PreparedStatement ps=null;
			try
			{
	String insertQuery="insert into enrollment(name,course_name,email,phone,city,address,gender,date)values"
			+ "(?,?,?,?,?,?,?,?)";
				ps=con.prepareStatement(insertQuery);
				//prepareStatement passes the query to DB -> DB parses the query and compile
				//compilled query gets stored into a buffer(memmory area)
				//and assign that address to ps
				ps.setString(1,sname);
				ps.setString(2,cname);
				ps.setString(3,email);
				ps.setString(4,phone);
				ps.setString(5,city);
				ps.setString(6,address);
				ps.setString(7,role);
				ps.setDate(8, new java.sql.Date(date.getTime()));
				System.out.println(ps);
				int status=ps.executeUpdate();//insert data into database table (course)
				if(status>0)
				{
					JOptionPane.showMessageDialog(this,"Course Added Successfully");
					txtname.setText("");
					txtcoursename.setText("");
					txtemail.setText("");
					txtphone.setText("");
					txtcity.setText("");
					textArea.setText("");
					rdmale.setText("");
					rdfemale.setText("");
				}
			}
			catch(SQLException se)
			{
				se.printStackTrace();
			}
		}
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		create();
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
			create();
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
