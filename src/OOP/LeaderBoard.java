package OOP;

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
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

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
					LeaderBoard frame = new LeaderBoard();
					frame.setVisible(false);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LeaderBoard() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1150, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(120, 45, 800, 543);
		contentPane.add(scrollPane);
		
		String[] column= {"ID", "Name", "Level", "Country", "Scores","Overall Score"};
		DefaultTableModel tableModel=new DefaultTableModel(column, 0);
		 CompetitorList list=new CompetitorList();
		 list.loadAllCompetitors();
		 for(Competitor c : list.getCompetitorList()) {
			 tableModel.addRow(new Object[] {c.getCompetitiorId(),c.getName(),c.getLevel(),c.getCountry(),Arrays.toString(c.getScore()),c.getOverallScore()});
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
		
		JButton btnNewButton = new JButton("Details");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TopSecrerDetails label=new TopSecrerDetails();
				label.setVisible(true);
			}
		});
		btnNewButton.setBounds(850, 11, 89, 23);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				InsertDetailsGUI label=new InsertDetailsGUI();
				label.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(976, 11, 89, 23);
		contentPane.add(btnNewButton_1);
	}
}
