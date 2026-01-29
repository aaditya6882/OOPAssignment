package OOP;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

public class TopSecrerDetails extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TopSecrerDetails frame = new TopSecrerDetails();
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
	public TopSecrerDetails() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1150, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel ShortDetails = new JLabel("");
		ShortDetails.setBounds(76, 192, 921, 122);
		contentPane.add(ShortDetails);
		
		JLabel FullDetails = new JLabel("");
		FullDetails.setBounds(76, 32, 921, 139);
		contentPane.add(FullDetails);
		
		JLabel lblNewLabel = new JLabel("Statical Summary");
		lblNewLabel.setBounds(76, 350, 116, 14);
		contentPane.add(lblNewLabel);
		
		JLabel CompetitorNo = new JLabel("");
		CompetitorNo.setBounds(76, 391, 601, 35);
		contentPane.add(CompetitorNo);
		
		JLabel HighestScore = new JLabel("");
		HighestScore.setBounds(76, 466, 367, 27);
		contentPane.add(HighestScore);
		
		JLabel lblNewLabel_1 = new JLabel("Frequency of Individual Score");
		lblNewLabel_1.setBounds(76, 533, 356, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel Frequency = new JLabel("");
		Frequency.setBounds(89, 599, 332, 27);
		contentPane.add(Frequency);
		
		
		
		CompetitorList list = new CompetitorList();
	    list.loadAllCompetitors();

	    Competitor top = list.getTopPerformer();

	    FullDetails.setText("<html>" + top.getFullDetails() + "</html>");
	    ShortDetails.setText(top.getShortDetails());

	    CompetitorNo.setText("Total Competitors: " + list.getTotalCompetitors());
	    HighestScore.setText("Highest Overall Score: " +
	            String.format("%.2f", top.getOverallScore()));

	    int[] freq = list.getScoreFrequencies();
	    Frequency.setText(
	            "1:" + freq[1] + "  2:" + freq[2] + "  3:" + freq[3] +
	            "  4:" + freq[4] + "  5:" + freq[5]
	    );
	}
}
