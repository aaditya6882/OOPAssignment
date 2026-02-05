package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Database.InsertIntoTable;
import backend.CompetitionLevel;
import backend.Competitor;
import backend.Name;

import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.JSeparator;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTable;
import java.awt.Color;

public class Login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fullName;
	private JTextField country;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
//					InsertDetailsGUI frame = new InsertDetailsGUI();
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
	public Login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 738, 569);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		fullName = new JTextField();
		fullName.setBounds(223, 133, 327, 38);
		contentPane.add(fullName);
		fullName.setColumns(10);

		JComboBox level = new JComboBox();
		level.setModel(new DefaultComboBoxModel(new String[] { "BEGINNER", "INTERMEDIATE", "ADVANCED" }));
		level.setBounds(223, 221, 327, 38);
		contentPane.add(level);

		country = new JTextField();
		country.setBounds(223, 310, 327, 38);
		contentPane.add(country);
		country.setColumns(10);

		JButton btnNewButton_2 = new JButton("Login");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nameText = fullName.getText().trim();
				String selectedLevel = level.getSelectedItem().toString();
				String countryText = country.getText().trim();
				if (nameText.isEmpty() || countryText.isEmpty()) {
					JOptionPane.showMessageDialog(null, "All Fields Are Required", "Warning",
							JOptionPane.WARNING_MESSAGE);
					return;
				}
				String[] parts = nameText.split(" ", 2);
				Name name = new Name(parts[0], parts.length > 1 ? parts[1] : "");

				int[] scores = { 0, 0, 0, 0, 0 };
				Competitor competitor = new Competitor(0, name,
						CompetitionLevel.valueOf(selectedLevel), countryText, scores);
				InsertIntoTable insert = new InsertIntoTable();
				int generatedId = insert.insertIntoTable(competitor);
				Dashboard dashboard = new Dashboard(competitor);
				dashboard.setVisible(true);
				dispose();
			}
		});
		btnNewButton_2.setBounds(223, 393, 327, 38);
		contentPane.add(btnNewButton_2);

		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBackground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 25));
		lblNewLabel.setBounds(101, 129, 81, 38);
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Level");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 25));
		lblNewLabel_1.setBounds(101, 221, 90, 38);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Country");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 25));
		lblNewLabel_2.setBounds(101, 306, 96, 38);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Quiz Application");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 30));
		lblNewLabel_3.setBounds(223, 33, 327, 31);
		contentPane.add(lblNewLabel_3);
	}
}
