package GUI;

import java.awt.EventQueue;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Database.InsertIntoTable;
import Database.UpdateTable;
import backend.Competitor;
import backend.Questions;
import backend.Quiz;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.lang.System.Logger.Level;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;


public class QuizGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
//					QuizGUI frame = new QuizGUI("BEGINNER");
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
	public QuizGUI(Competitor competitor) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1050, 700);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setForeground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel roundLabel = new JLabel("Round 1 of 5");
		roundLabel.setForeground(new Color(255, 255, 255));
		roundLabel.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 50));
		roundLabel.setForeground(new Color(255, 255, 255));
		roundLabel.setBounds(622, 238, 320, 240);
		contentPane.add(roundLabel);
		
		
		JLabel question = new JLabel("Qusetion");
		question.setFont(new Font("Arial", Font.PLAIN, 25));
		question.setForeground(new Color(255, 255, 255));
		question.setBounds(129, 125, 673, 82);
		contentPane.add(question);

		JRadioButton option1 = new JRadioButton("New radio button");
		option1.setFont(new Font("Arial", Font.PLAIN, 15));
		option1.setBackground(new Color(0, 0, 0));
		option1.setForeground(new Color(255, 255, 255));
		option1.setToolTipText("");
		option1.setBounds(164, 245, 303, 40);
		contentPane.add(option1);

		JRadioButton option2 = new JRadioButton("New radio button");
		option2.setFont(new Font("Arial", Font.PLAIN, 15));
		option2.setForeground(new Color(255, 255, 255));
		option2.setBackground(new Color(0, 0, 0));
		option2.setBounds(164, 297, 303, 40);
		contentPane.add(option2);

		JRadioButton option3 = new JRadioButton("New radio button");
		option3.setFont(new Font("Arial", Font.PLAIN, 15));
		option3.setForeground(new Color(255, 255, 255));
		option3.setBackground(new Color(0, 0, 0));
		option3.setBounds(164, 350, 303, 40);
		contentPane.add(option3);

		JRadioButton option4 = new JRadioButton("New radio button");
		option4.setFont(new Font("Arial", Font.PLAIN, 15));
		option4.setForeground(new Color(255, 255, 255));
		option4.setBackground(new Color(0, 0, 0));
		option4.setBounds(164, 401, 303, 40);
		contentPane.add(option4);

		ButtonGroup group = new ButtonGroup();
		group.add(option1);
		group.add(option2);
		group.add(option3);
		group.add(option4);

		Quiz quiz = new Quiz(competitor.getLevel().toString());
		
		 if (!quiz.questions.isEmpty()) {
	            Questions q = quiz.questions.get(quiz.currentIndex);
	            question.setText("<html>" + q.getQuestion() + "</html>");
	            option1.setText(q.getA());
	            option2.setText(q.getB());
	            option3.setText(q.getC());
	            option4.setText(q.getD());
	        }
		 
		JButton btnNewButton = new JButton("Next");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
	              Questions q = quiz.questions.get(quiz.currentIndex);

	                String selected = null;
	                if (option1.isSelected()) selected = option1.getText();
	                else if (option2.isSelected()) selected = option2.getText();
	                else if (option3.isSelected()) selected = option3.getText();
	                else if (option4.isSelected()) selected = option4.getText();

	                quiz.answerCurrentQuestion(selected);

	                if (quiz.isFinished()) {
	                    competitor.setScore(quiz.getRoundScores());

	                    UpdateTable insert = new UpdateTable();
	                    insert.updateCompetitor(competitor);

	                    JOptionPane.showMessageDialog(contentPane, "Quiz Finished!\nScores saved to database!");
	                    Dashboard dashboard=new Dashboard(competitor);
	                    dashboard.setVisible(true);
	                    dispose();
	                }
	                else {
	                    Questions nextQ = quiz.questions.get(quiz.currentIndex);
	                    question.setText("<html>" + nextQ.getQuestion() + "</html>");
	                    option1.setText(nextQ.getA());
	                    option2.setText(nextQ.getB());
	                    option3.setText(nextQ.getC());
	                    option4.setText(nextQ.getD());
	                    group.clearSelection();
	                    roundLabel.setText("Round " + quiz.getCurrentRoundNumber() + " of 5");
	                }
			}
		});
		btnNewButton.setBounds(184, 460, 129, 23);
		contentPane.add(btnNewButton);
		
	}
	
}
