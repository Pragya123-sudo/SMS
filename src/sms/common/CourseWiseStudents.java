package sms.common;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.*;
public class CourseWiseStudents extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtcoursename;
	private JButton btngo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CourseWiseStudents frame = new CourseWiseStudents();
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
	public CourseWiseStudents() {
		setTitle("Course Wise Student");
		setIconImage(Toolkit.getDefaultToolkit().getImage(CourseWiseStudents.class.getResource("/sms/image/book.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(91, 91, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Course Name");
		lblNewLabel.setIcon(new ImageIcon(CourseWiseStudents.class.getResource("/sms/image/online-course.png")));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(69, 58, 122, 32);
		contentPane.add(lblNewLabel);
		
		txtcoursename = new JTextField();
		txtcoursename.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		txtcoursename.setBounds(252, 58, 122, 32);
		contentPane.add(txtcoursename);
		txtcoursename.setColumns(10);
		
		btngo = new JButton("Go");
		btngo.addActionListener(this);
		btngo.addKeyListener(this);
		btngo.setIcon(new ImageIcon(CourseWiseStudents.class.getResource("/sms/image/application.png")));
		btngo.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btngo.setBounds(176, 147, 89, 25);
		contentPane.add(btngo);
	}
	public void create()
	{
		String cname=txtcoursename.getText();
		if(cname.isEmpty())
			JOptionPane.showMessageDialog(this,"Data Required for Login");
		System.out.println(cname);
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
