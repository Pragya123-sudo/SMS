package sms.admin;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.*;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
public class DeleteCourse extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtname;
	private JButton btndelete;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteCourse frame = new DeleteCourse();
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
	public DeleteCourse() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(DeleteCourse.class.getResource("/sms/image/delete (1).png")));
		setTitle("Delete Course");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(119, 119, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Course Name");
		lblNewLabel.setIcon(new ImageIcon(DeleteCourse.class.getResource("/sms/image/online-course.png")));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(43, 55, 131, 26);
		contentPane.add(lblNewLabel);
		
		txtname = new JTextField();
		txtname.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		txtname.setBounds(225, 55, 131, 26);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		btndelete = new JButton("Delete");
		btndelete.setIcon(new ImageIcon(DeleteCourse.class.getResource("/sms/image/delete.png")));
		btndelete.addActionListener(this);
		btndelete.addKeyListener(this);
		btndelete.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btndelete.setBounds(144, 141, 115, 35);
		contentPane.add(btndelete);
	}
	public void create()
	{
		String cname=txtname.getText();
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
