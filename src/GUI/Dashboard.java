package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import backend.CompetitionLevel;
import backend.Competitor;
import backend.Name;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;

public class Dashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
//					Dashboard frame = new Dashboard();
//					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Dashboard(Competitor competitor) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 801, 549);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setForeground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton StartQuiz = new JButton("Start Quiz");
		StartQuiz.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				QuizGUI frame = new QuizGUI(competitor);
				frame.setVisible(true);
				dispose();
			}
		});
		StartQuiz.setBounds(296, 125, 199, 46);
		contentPane.add(StartQuiz);
		
		JButton leaderboard = new JButton("LeaderBoard");
		leaderboard.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LeaderBoard frame = new LeaderBoard(competitor);
				frame.setVisible(true);
				dispose();
			}
		});
		leaderboard.setBounds(296, 202, 199, 46);
		contentPane.add(leaderboard);
		
		JButton Details = new JButton("Details");
		Details.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Details label = new Details(competitor);
				label.setVisible(true);
				dispose();
			}
		});
		Details.setBounds(296, 282, 199, 46);
		contentPane.add(Details);
		
		JButton btnNewButton = new JButton("Quit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Login login=new Login();
				login.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setBounds(296, 365, 199, 46);
		contentPane.add(btnNewButton);
		
		JLabel hello = new JLabel("New label");
		hello.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 35));
		hello.setForeground(new Color(255, 255, 255));
		hello.setBounds(263, 39, 338, 39);
		contentPane.add(hello);
		hello.setText("Hello " + competitor.getName().getFullName());
	}
}
