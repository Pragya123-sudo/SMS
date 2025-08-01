package sms.counselor;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.border.LineBorder;

import sms.dbinfo.DBConnection;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Toolkit;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class DeleteStudent extends JFrame implements ActionListener,KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtphone;
	private JButton btndelete;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteStudent frame = new DeleteStudent();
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
	public DeleteStudent() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(DeleteStudent.class.getResource("/sms/image/delete (1).png")));
		setTitle("Delete Student");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(89, 89, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));
		setLocationRelativeTo(null);//it will place the frame on center
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Phone Number");
		lblNewLabel.setIcon(new ImageIcon(DeleteStudent.class.getResource("/sms/image/phone.png")));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(61, 75, 119, 25);
		contentPane.add(lblNewLabel);
		
		txtphone = new JTextField();
		txtphone.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		txtphone.setBounds(251, 75, 119, 23);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		btndelete = new JButton("Delete");
		btndelete.addActionListener(this);
		btndelete.addKeyListener(this);
		btndelete.setIcon(new ImageIcon(DeleteStudent.class.getResource("/sms/image/delete.png")));
		btndelete.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btndelete.setBounds(171, 155, 105, 23);
		contentPane.add(btndelete);
	}
	public void create()
	{
		String phone=txtphone.getText();
		System.out.println(phone);
		if(phone.isEmpty())
			JOptionPane.showMessageDialog(this,"Data Required for Login");
		else
		{
			try
			{
				Connection con=DBConnection.openConnection();
				PreparedStatement ps=null;
				String query="delete from enrollment where phone=?";
				ps=con.prepareStatement(query);
				ps.setString(1,phone);
				int status=ps.executeUpdate();
				if(status>0)
				{
					JOptionPane.showMessageDialog(this, phone+" has been deleted");
				}
				else
				{
					JOptionPane.showMessageDialog(contentPane, phone+" Phone number not matched");
				}
			}
			catch(Exception e)
			{
				JOptionPane.showMessageDialog(contentPane, e);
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
