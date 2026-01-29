package OOP;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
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

public class InsertDetailsGUI extends JFrame {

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
					InsertDetailsGUI frame = new InsertDetailsGUI();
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
	public InsertDetailsGUI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1150, 700);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		fullName = new JTextField();
		fullName.setBounds(404, 133, 327, 38);
		contentPane.add(fullName);
		fullName.setColumns(10);
		
		JComboBox level = new JComboBox();
		level.setModel(new DefaultComboBoxModel(new String[] {"BEGINNER", "INTERMEDIATE", "ADVANCED"}));
		level.setBounds(404, 225, 327, 38);
		contentPane.add(level);
		
		country = new JTextField();
		country.setBounds(404, 310, 327, 38);
		contentPane.add(country);
		country.setColumns(10);
		
		JButton btnNewButton = new JButton("LeaderBoard");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LeaderBoard frame = new LeaderBoard();
				frame.setVisible(true);
			}
		});
		btnNewButton.setBounds(404, 463, 327, 38);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_2 = new JButton("Play Quiz");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 String nameText = fullName.getText().trim();
			     String selectedLevel = level.getSelectedItem().toString();
			     String countryText = country.getText().trim();
			     if (nameText.isEmpty() || countryText.isEmpty()) {
			    	 JOptionPane.showMessageDialog(
			    		        null,
			    		        "All Fields Are Required",
			    		        "Warning",
			    		        JOptionPane.WARNING_MESSAGE
			    		);
			    	 return;
			     }
			     String[] parts = nameText.split(" ", 2);
			        Name name = new Name(
			                parts[0],
			                parts.length > 1 ? parts[1] : ""
			        );

			        double[] scores = {0, 0, 0, 0, 0};
			        Competitor competitor = new Competitor(
			                (int)(Math.random() * 10000),
			                name,
			                CompetitionLevel.valueOf(selectedLevel),
			                countryText,
			                scores
			        );

			        InsertIntoTable insert = new InsertIntoTable();
			        insert.insertIntoTable(competitor);
			}
		});
		btnNewButton_2.setBounds(404, 388, 327, 38);
		contentPane.add(btnNewButton_2);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBackground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 25));
		lblNewLabel.setBounds(272, 129, 81, 38);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Level");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 25));
		lblNewLabel_1.setBounds(272, 221, 90, 38);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Country");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 25));
		lblNewLabel_2.setBounds(272, 306, 96, 38);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Quiz Application");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 30));
		lblNewLabel_3.setBounds(391, 25, 327, 31);
		contentPane.add(lblNewLabel_3);
	}
}
