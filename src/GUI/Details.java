package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import backend.Competitor;
import backend.CompetitorList;

import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;

public class Details extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField ID;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
//					TopSecrerDetails frame = new TopSecrerDetails();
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
	public Details(Competitor competitor) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1307, 598);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel ShortDetails = new JLabel("");
		ShortDetails.setForeground(new Color(255, 255, 255));
		ShortDetails.setFont(new Font("Arial", Font.PLAIN, 25));
		ShortDetails.setBounds(22, 421, 550, 80);
		contentPane.add(ShortDetails);

		JLabel FullDetails = new JLabel("");
		FullDetails.setForeground(new Color(255, 255, 255));
		FullDetails.setFont(new Font("Arial", Font.PLAIN, 25));
		FullDetails.setBackground(new Color(255, 255, 255));
		FullDetails.setBounds(22, 240, 710, 100);
		contentPane.add(FullDetails);

		JLabel lblNewLabel = new JLabel("Statical Summary");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 35));
		lblNewLabel.setBounds(833, 192, 314, 49);
		contentPane.add(lblNewLabel);

		JLabel CompetitorNo = new JLabel("");
		CompetitorNo.setForeground(new Color(255, 255, 255));
		CompetitorNo.setFont(new Font("Arial", Font.PLAIN, 25));
		CompetitorNo.setBounds(833, 271, 306, 35);
		contentPane.add(CompetitorNo);

		JLabel HighestScore = new JLabel("");
		HighestScore.setFont(new Font("Arial", Font.PLAIN, 25));
		HighestScore.setForeground(new Color(255, 255, 255));
		HighestScore.setBounds(833, 329, 367, 27);
		contentPane.add(HighestScore);

		JLabel lblNewLabel_1 = new JLabel("Frequency of Individual Score");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 25));
		lblNewLabel_1.setBounds(833, 390, 356, 27);
		contentPane.add(lblNewLabel_1);
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(833, 451, 409, 41);
		contentPane.add(scrollPane);

		CompetitorList list = new CompetitorList();
		list.loadAllCompetitors();
		int id = competitor.getCompetitiorId();
		Competitor found = list.findCompetitorById(id);

		FullDetails.setText("<html>" + found.getFullDetails() + "</html>");
		ShortDetails.setText(found.getShortDetails());
		Competitor top = list.getTopPerformer();
		CompetitorNo.setText("Total Competitors: " + list.getTotalCompetitors());
		HighestScore.setText("Highest Overall Score: " + String.format("%.2f", top.getOverallScore()));

		int[] freq = list.getScoreFrequencies();

		String[] column = { "Scores", "1", "2", "3", "4", "5" };
		DefaultTableModel tableModel = new DefaultTableModel(column, 0);
		tableModel.addRow(new Object[] { "Frequency", freq[1], freq[2], freq[3], freq[4], freq[5] });

		table = new JTable();
		tableModel.setRowCount(1);
		table.setModel(tableModel);
		table.setForeground(new Color(0, 0, 0));
		table.setBackground(new Color(255, 255, 255));
		scrollPane.setViewportView(table);

		JLabel lblNewLabel_2 = new JLabel("Short Details");
		lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 35));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(22, 368, 234, 35);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Full Details");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("Arial", Font.BOLD, 35));
		lblNewLabel_3.setBounds(22, 171, 190, 35);
		contentPane.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Details");
		lblNewLabel_4.setForeground(new Color(255, 255, 255));
		lblNewLabel_4.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 45));
		lblNewLabel_4.setBounds(545, 25, 254, 35);
		contentPane.add(lblNewLabel_4);

		JButton btnNewButton = new JButton("Back");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Dashboard dashboard = new Dashboard(competitor);
				dashboard.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.ITALIC, 10));
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setBounds(1116, 11, 154, 23);
		contentPane.add(btnNewButton);

		ID = new JTextField();
		ID.setBounds(205, 37, 154, 27);
		contentPane.add(ID);
		ID.setColumns(10);

		JLabel lblNewLabel_5 = new JLabel("Competitor Id");
		lblNewLabel_5.setFont(new Font("Arial", Font.PLAIN, 25));
		lblNewLabel_5.setForeground(new Color(255, 255, 255));
		lblNewLabel_5.setBounds(22, 34, 160, 32);
		contentPane.add(lblNewLabel_5);

		JButton btnNewButton_1 = new JButton("Look");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(ID.getText());

					Competitor found = list.findCompetitorById(id);

					if (found != null) {
						FullDetails.setText("<html>" + found.getFullDetails() + "</html>");
						ShortDetails.setText(found.getShortDetails());
					} else {
						javax.swing.JOptionPane.showMessageDialog(null, "Competitor not found!", "Error",
								javax.swing.JOptionPane.ERROR_MESSAGE);
					}

				} catch (NumberFormatException ex) {
					javax.swing.JOptionPane.showMessageDialog(null, "Please enter a valid ID number", "Invalid Input",
							javax.swing.JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		btnNewButton_1.setBounds(212, 89, 147, 27);
		contentPane.add(btnNewButton_1);

	}
}
