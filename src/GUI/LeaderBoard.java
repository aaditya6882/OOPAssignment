package GUI;

import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JList;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import backend.AdvancedCompitetor;
import backend.BeginnerCompetitor;
import backend.CompetitionLevel;
import backend.Competitor;
import backend.CompetitorList;
import backend.IntermediateCompetitor;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class LeaderBoard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
//					LeaderBoard frame = new LeaderBoard();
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
	public LeaderBoard(Competitor competitor) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1150, 700);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(120, 45, 800, 543);
		contentPane.add(scrollPane);

		String[] column = { "ID", "Name", "Level", "Country", "Scores", "Overall Score" };
		DefaultTableModel tableModel = new DefaultTableModel(column, 0);
		CompetitorList list = new CompetitorList();
		list.loadAllCompetitors();
		for (Competitor c : list.getCompetitorList()) {
			Competitor competitors;
			if (c.getLevel() == CompetitionLevel.BEGINNER) {
				competitors = new BeginnerCompetitor(c.getCompetitiorId(), c.getName(), c.getCountry(), c.getScore());
			} else if (c.getLevel() == CompetitionLevel.INTERMEDIATE) {
				competitors = new IntermediateCompetitor(c.getCompetitiorId(), c.getName(), c.getCountry(),
						c.getScore());
			} else {
				competitors = new AdvancedCompitetor(c.getCompetitiorId(), c.getName(), c.getCountry(), c.getScore());
			}
			tableModel.addRow(new Object[] { c.getCompetitiorId(), c.getName(), c.getLevel(), c.getCountry(),
					Arrays.toString(c.getScore()), String.format("%.2f", competitors.getOverallScore()) });
		}

		table = new JTable();
//		table.setModel(new DefaultTableModel(
//			new Object[][] {
//			},
//			new String[] {
//				"ID", "Name", "Level", "Country", "Scores", "Overall Score"
//			}
//		));
		table.setModel(tableModel);
		scrollPane.setViewportView(table);

		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Dashboard label = new Dashboard(competitor);
				label.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setBounds(976, 11, 89, 23);
		contentPane.add(btnNewButton_1);
	}
}
