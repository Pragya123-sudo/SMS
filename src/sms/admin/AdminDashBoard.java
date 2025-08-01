package sms.admin;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Frame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.Toolkit;
import javax.swing.border.LineBorder;

import sms.common.LoginFrame;

import java.awt.Color;
import java.awt.event.*;
public class AdminDashBoard extends JFrame implements ActionListener,WindowListener {

	private JMenuItem mi_addcourse,mi_updatecourse,mi_deletecourse,mi_allcourses,mi_allstudents,mi_coursewise;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminDashBoard frame = new AdminDashBoard();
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
	public AdminDashBoard() {
		this.addWindowListener(this);//obj of the class where listener is being implemented
		//source
		setIconImage(Toolkit.getDefaultToolkit().getImage(AdminDashBoard.class.getResource("/sms/image/software-engineer.png")));
		setExtendedState(Frame.MAXIMIZED_BOTH);
		setTitle("Admin DashBoard");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnCourse = new JMenu("Course");
		menuBar.add(mnCourse);
		
		mi_addcourse = new JMenuItem("Add");
		mi_addcourse.addActionListener(this);
		mnCourse.add(mi_addcourse);
		
		mi_updatecourse = new JMenuItem("Update");
		mi_updatecourse.addActionListener(this);
		mnCourse.add(mi_updatecourse);
		
		mi_deletecourse = new JMenuItem("Delete");
		mi_deletecourse.addActionListener(this);
		mnCourse.add(mi_deletecourse);
		
		JMenu mnReport = new JMenu("Reports");
		menuBar.add(mnReport);
		
		mi_allcourses = new JMenuItem("All Courses");
		mi_allcourses.addActionListener(this);
		mnReport.add(mi_allcourses);
		
		mi_allstudents = new JMenuItem("All Students");
		mi_allstudents.addActionListener(this);
		mnReport.add(mi_allstudents);
		
		JMenu mnSearch = new JMenu("Search");
		menuBar.add(mnSearch);
		
		mi_coursewise = new JMenuItem("Course Wise Students");
		mi_coursewise.addActionListener(this);
		mnSearch.add(mi_coursewise);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(117, 117, 255));
		contentPane.setForeground(new Color(119, 119, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Admin frame");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(162, 22, 97, 24);
		contentPane.add(lblNewLabel);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Menu is Clicked");
		String caption=e.getActionCommand();
		if(caption.equalsIgnoreCase("Add"))
		{
			System.out.println("Add is Clicked");
			AddCourse course=new AddCourse();
			course.setVisible(true);
		}
		if(caption.equalsIgnoreCase("Update"))
		{
			System.out.println("Update is Clicked");
			UpdateCourse course=new UpdateCourse();
			course.setVisible(true);
		}
		if(caption.equalsIgnoreCase("Delete"))
		{
			System.out.println("Delete is Clicked");
			DeleteCourse course=new DeleteCourse();
			course.setVisible(true);
		}
	}

	@Override
	public void windowOpened(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowClosing(WindowEvent e) {
		JOptionPane.showMessageDialog(this,"ThankYou for using the Software");
		LoginFrame login=new LoginFrame();
		login.setVisible(true);
	}

	@Override
	public void windowClosed(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowIconified(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowDeiconified(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowActivated(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowDeactivated(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}
}
