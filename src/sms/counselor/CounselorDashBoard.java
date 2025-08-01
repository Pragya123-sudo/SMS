package sms.counselor;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Toolkit;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.Color;
import javax.swing.border.LineBorder;

import sms.admin.AddCourse;
import sms.common.LoginFrame;

import java.awt.event.*;
public class CounselorDashBoard extends JFrame implements ActionListener,WindowListener {
	
	private JMenuItem mi_enroll,mi_update,mi_delete,mi_allcourse,mi_allstudents,mi_coursewise;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CounselorDashBoard frame = new CounselorDashBoard();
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
	public CounselorDashBoard() {
		this.addWindowListener(this);
		setIconImage(Toolkit.getDefaultToolkit().getImage(CounselorDashBoard.class.getResource("/sms/image/consulting.png")));
		setExtendedState(Frame.MAXIMIZED_BOTH);
		setTitle("Counselor DashBoard");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 160), 4));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Counselor");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(168, 30, 75, 25);
		contentPane.add(lblNewLabel);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 511, 22);
		contentPane.add(menuBar);
		
		JMenu mnAdmission = new JMenu("Admission");
		menuBar.add(mnAdmission);
		
		mi_enroll = new JMenuItem("Enroll");
		mi_enroll.addActionListener(this);
		mnAdmission.add(mi_enroll);
		
		mi_update = new JMenuItem("Update");
		mi_update.addActionListener(this);
		mnAdmission.add(mi_update);
		
		mi_delete = new JMenuItem("Delete");
		mi_delete.addActionListener(this);
		mnAdmission.add(mi_delete);
		
		JMenu mnReport = new JMenu("Reports");
		menuBar.add(mnReport);
		
		mi_allcourse = new JMenuItem("All Courses");
		mi_allcourse.addActionListener(this);
		mnReport.add(mi_allcourse);
		
		mi_allstudents = new JMenuItem("All Students");
		mi_allstudents.addActionListener(this);
		mnReport.add(mi_allstudents);
		
		JMenu mnSearch = new JMenu("Search");
		menuBar.add(mnSearch);
		
		mi_coursewise = new JMenuItem("Course Wise Students");
		mi_coursewise.addActionListener(this);
		mnSearch.add(mi_coursewise);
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

	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Menu is Clicked");
		String caption=e.getActionCommand();
		if(caption.equalsIgnoreCase("Enroll"))
		{
			System.out.println("Enroll is Clicked");
			StudentEnrollment enroll=new StudentEnrollment();
			enroll.setVisible(true);
		}
		if(caption.equalsIgnoreCase("Update"))
		{
			System.out.println("Update is Clicked");
			UpdateStudent std=new UpdateStudent();
			std.setVisible(true);
		}
		if(caption.equalsIgnoreCase("Delete"))
		{
			System.out.println("Delete is Clicked");
			DeleteStudent std=new DeleteStudent();
			std.setVisible(true);
		}
	}
}
