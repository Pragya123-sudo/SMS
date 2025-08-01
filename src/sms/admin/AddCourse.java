package sms.admin;

import java.awt.EventQueue;
import java.sql.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import javax.swing.border.LineBorder;

import sms.dbinfo.DBConnection;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.*;
public class AddCourse extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtname;
	private JTextField txtfees;
	private JTextField txtduration;
	private JButton btnsubmit;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddCourse frame = new AddCourse();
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
	public AddCourse() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(AddCourse.class.getResource("/sms/image/online-course.png")));
		setTitle("Add Course");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);//to close the current frame
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(111, 191, 196));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 128), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Course Name");
		lblNewLabel_1.setIcon(new ImageIcon(AddCourse.class.getResource("/sms/image/online-course.png")));
		lblNewLabel_1.setForeground(new Color(0, 0, 160));
		lblNewLabel_1.setBounds(52, 43, 139, 34);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("COURSE DETAILS");
		lblNewLabel.setBounds(149, 11, 139, 21);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 17));
		contentPane.add(lblNewLabel);
		
		txtname = new JTextField();
		txtname.setToolTipText("Enter Course Name");
		txtname.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		txtname.setBounds(232, 52, 118, 20);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Course Fee");
		lblNewLabel_2.setIcon(new ImageIcon(AddCourse.class.getResource("/sms/image/assets.png")));
		lblNewLabel_2.setForeground(new Color(0, 0, 160));
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_2.setBounds(52, 93, 118, 34);
		contentPane.add(lblNewLabel_2);
		
		txtfees = new JTextField();
		txtfees.setToolTipText("Enter Course Fee");
		txtfees.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		txtfees.setBounds(232, 101, 118, 20);
		contentPane.add(txtfees);
		txtfees.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Course Duration");
		lblNewLabel_3.setIcon(new ImageIcon(AddCourse.class.getResource("/sms/image/hourglass.png")));
		lblNewLabel_3.setForeground(new Color(0, 0, 160));
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_3.setBounds(52, 138, 139, 34);
		contentPane.add(lblNewLabel_3);
		
		txtduration = new JTextField();
		txtduration.setToolTipText("Enter Course Duration");
		txtduration.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		txtduration.setBounds(232, 144, 118, 20);
		contentPane.add(txtduration);
		txtduration.setColumns(10);
		
		btnsubmit = new JButton("Submit");
		btnsubmit.addActionListener(this);
		btnsubmit.addKeyListener(this);
		btnsubmit.setIcon(new ImageIcon(AddCourse.class.getResource("/sms/image/application.png")));
		btnsubmit.setForeground(new Color(0, 64, 128));
		btnsubmit.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btnsubmit.setBounds(155, 190, 133, 23);
		contentPane.add(btnsubmit);
	}
	
	public void create()
	{
		String cname=txtname.getText();
		String cfee=txtfees.getText();
		String cduration=txtduration.getText();
		boolean flag=true;
		if(cname.isEmpty()||cfee.isEmpty()||cduration.isEmpty())
		{
			JOptionPane.showMessageDialog(this,"Data Required for Login");
			System.out.println(cname+" "+cfee+" "+cduration);
		}
		else
		{
			Connection con=DBConnection.openConnection();//address of the sms_db
			PreparedStatement ps=null;
			try
			{
				ResultSet rs;
				String selectQuery="select * from course";
				ps=con.prepareStatement(selectQuery);
				rs=ps.executeQuery();
				while(rs.next())
				{
					String temp=rs.getString(1);
					if(temp.equalsIgnoreCase(cname))
						flag=false;
				}
				if(flag)
				{
					String insertQuery="insert into course(course_name, course_fee, course_duration)"
							+ "values(?,?,?)";
					ps=con.prepareStatement(insertQuery);
					//prepareStatement passes the query to DB -> DB parses the query and compile
					//compilled query gets stored into a buffer(memmory area)
					//and assign that address to ps
					ps.setString(1,cname);
					ps.setInt(2,Integer.parseInt(cfee));
					ps.setString(3,cduration);
					System.out.println(ps);
					int status=ps.executeUpdate();//insert data into database table (course)
					if(status>0)
					{
						JOptionPane.showMessageDialog(this,"Course Added Successfully");
						txtname.setText("");
						txtfees.setText("");
						txtduration.setText("");
					}
				}
				else
					JOptionPane.showMessageDialog(null,"Duplicate value");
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
