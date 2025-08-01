package sms.counselor;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import sms.dbinfo.DBConnection;

import java.awt.Color;
import javax.swing.JComboBox;
import java.awt.Font;
import java.awt.TextArea;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.Toolkit;
public class UpdateStudent extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtname;
	private JTextField txtphone;
	private JTextArea textArea;
	private JComboBox comboBox;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateStudent frame = new UpdateStudent();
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
	public UpdateStudent() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(UpdateStudent.class.getResource("/sms/image/student.png")));
		setTitle("Update Student");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(106, 106, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		comboBox = new JComboBox();
		comboBox.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		comboBox.setBounds(143, 32, 141, 29);
		contentPane.add(comboBox);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setIcon(new ImageIcon(UpdateStudent.class.getResource("/sms/image/update.png")));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(52, 78, 77, 24);
		contentPane.add(lblNewLabel);
		
		txtname = new JTextField();
		txtname.setBounds(238, 77, 117, 24);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Phone");
		lblNewLabel_1.setIcon(new ImageIcon(UpdateStudent.class.getResource("/sms/image/phone.png")));
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_1.setBounds(52, 125, 77, 24);
		contentPane.add(lblNewLabel_1);
		
		txtphone = new JTextField();
		txtphone.setBounds(238, 125, 117, 23);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		textArea = new JTextArea();
		textArea.setBounds(238, 164, 134, 29);
		contentPane.add(textArea);
		
		JLabel lblNewLabel_2 = new JLabel("Address");
		lblNewLabel_2.setIcon(new ImageIcon(UpdateStudent.class.getResource("/sms/image/location-pin.png")));
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_2.setBounds(52, 164, 87, 29);
		contentPane.add(lblNewLabel_2);
		
		JButton btnupdate = new JButton("Update");
		btnupdate.addActionListener(this);
		btnupdate.addKeyListener(this);
		btnupdate.setIcon(new ImageIcon(UpdateStudent.class.getResource("/sms/image/updated.png")));
		btnupdate.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btnupdate.setBounds(166, 213, 118, 23);
		contentPane.add(btnupdate);
	}
	
	public void create()
	{
		String sname=txtname.getText();
		String phone=txtname.getText();
		String address=textArea.getText();
		if(sname.isEmpty()||phone.isEmpty()||address.isEmpty())
			JOptionPane.showMessageDialog(this,"Data Required for Login");
		System.out.println(sname+" "+phone+" "+address);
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

	@Override
	public void actionPerformed(ActionEvent e) {
		create();
	}
}
