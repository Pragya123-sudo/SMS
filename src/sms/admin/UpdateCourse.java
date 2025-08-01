package sms.admin;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import sms.dbinfo.DBConnection;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Toolkit;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class UpdateCourse extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtfees;
	private JTextField txtduration;
	private JButton btnupdate;
	private JComboBox cmbcourse;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateCourse frame = new UpdateCourse();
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
	public UpdateCourse() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(UpdateCourse.class.getResource("/sms/image/update.png")));
		setTitle("Update Course");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(91, 91, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Course Name");
		lblNewLabel.setIcon(new ImageIcon(UpdateCourse.class.getResource("/sms/image/online-course.png")));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(60, 47, 117, 23);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Fees");
		lblNewLabel_1.setIcon(new ImageIcon(UpdateCourse.class.getResource("/sms/image/assets.png")));
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_1.setBounds(60, 81, 80, 42);
		contentPane.add(lblNewLabel_1);
		
		txtfees = new JTextField();
		txtfees.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		txtfees.setBounds(232, 90, 127, 23);
		contentPane.add(txtfees);
		txtfees.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Duration");
		lblNewLabel_2.setIcon(new ImageIcon(UpdateCourse.class.getResource("/sms/image/hourglass.png")));
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel_2.setBounds(60, 134, 94, 28);
		contentPane.add(lblNewLabel_2);
		
		txtduration = new JTextField();
		txtduration.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		txtduration.setBounds(232, 136, 127, 23);
		contentPane.add(txtduration);
		txtduration.setColumns(10);
		
		cmbcourse = new JComboBox();
		cmbcourse.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		cmbcourse.addActionListener(this);
		setCombo();
		cmbcourse.setBounds(232, 47, 127, 23);
		contentPane.add(cmbcourse);
		
		btnupdate = new JButton("Update");
		btnupdate.setIcon(new ImageIcon(UpdateCourse.class.getResource("/sms/image/updated.png")));
		btnupdate.addActionListener(this);
		btnupdate.addKeyListener(this);
		btnupdate.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btnupdate.setBounds(156, 189, 103, 23);
		contentPane.add(btnupdate);
	}
	public void setCombo()
	{
		Connection con=DBConnection.openConnection();// address of sms_db
		PreparedStatement ps=null;
		try
		{
			ResultSet rs;
			String selectQuery="select course_name from course";
			ps=con.prepareStatement(selectQuery);
			rs=ps.executeQuery();
			while(rs.next())
			{
				cmbcourse.addItem(rs.getString("course_name"));
			}
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null, e);
		}
	}
	public void create()
	{
		System.out.println(cmbcourse.getSelectedItem());
		String cfee=txtfees.getText();
		String cduration=txtduration.getText();
		String name=(String)cmbcourse.getSelectedItem();
		System.out.println(cfee+" "+cduration);
		if(cfee.isEmpty()||cduration.isEmpty())
			JOptionPane.showMessageDialog(this,"Data Required for Login");
		else 
		{
			Connection con=DBConnection.openConnection();// address of sms_db
			PreparedStatement ps=null;
			try
			{
				String query="update course set course_fee=?,course_duration=? where course_name=?";
				ps=con.prepareStatement(query);
				ps.setString(1,cfee);
				ps.setString(2,cduration);
				ps.setString(3,name);
				int status=ps.executeUpdate();
				if(status>0)
				{
					JOptionPane.showMessageDialog(null,"Updated Successfully....");
					System.out.println("fees "+cfee+" duration "+cduration);
					txtfees.setText("");
					txtduration.setText("");
				}
				else
				{
					JOptionPane.showMessageDialog(null,"Error while updating record....");
				}
			}
			catch(Exception e)
			{
				JOptionPane.showMessageDialog(null, e);
			}
		}
	}
	public void setvalue()
	{
		try
		{
			Connection con=DBConnection.openConnection();// address of sms_db
			ResultSet rs;
			PreparedStatement ps=null;
			String name=(String)cmbcourse.getSelectedItem();
			System.out.println(name);
			String query="select * from course where course_name=?";
			ps=con.prepareStatement(query);
			ps.setString(1,name);
			rs=ps.executeQuery();
			while(rs.next())
			{
				txtfees.setText(rs.getString(2));
				txtduration.setText(rs.getString(3));
			}
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null,e);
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
			create();
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String data="";
		Object sourse=e.getSource();
		if(sourse instanceof JButton)
		{
			JButton up=(JButton)sourse;
			data=up.getText();
		}
		if(data.equalsIgnoreCase("Update"))
			create();
		else
			setvalue();
	}
}
