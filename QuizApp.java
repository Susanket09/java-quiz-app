import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
class QuizApp extends JFrame implements ActionListener{
	String driverName = "org.sqlite.JDBC";
	String url = "jdbc:sqlite:quiz.db";
	String username = "";
	String password = "";
	
	ArrayList<String[]> questions = new ArrayList<String[]>();
	
	int current = 0;
	int score = 0;
	String playerName;
	String review = "";
	
	JLabel lblQuestion;
	JRadioButton r1, r2, r3, r4;
	ButtonGroup group;
	JButton btnNext;
	
	QuizApp(){
		playerName = JOptionPane.showInputDialog(null, "Enter your name:");
		if(playerName == null || playerName.trim().equals(""))
			playerName = "Guest";
		
		loadQuestions();
		
		setTitle("Quiz App - " + playerName);
		setSize(500, 300);
		setLayout(new GridLayout(6, 1));
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		lblQuestion = new JLabel();
		r1 = new JRadioButton();
		r2 = new JRadioButton();
		r3 = new JRadioButton();
		r4 = new JRadioButton();
		btnNext = new JButton("Next");
		
		group = new ButtonGroup();
		group.add(r1);
		group.add(r2);
		group.add(r3);
		group.add(r4);
		
		btnNext.addActionListener(this);
		
		add(lblQuestion);
		add(r1);
		add(r2);
		add(r3);
		add(r4);
		add(btnNext);
		
		showQuestion(0);
		setVisible(true);
	}
	void loadQuestions(){
		try{
			Class.forName(driverName);
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("SELECT * FROM sr_question");
			while(rs.next()){
				String row[] = new String[6];
				row[0] = rs.getString("q");
				row[1] = rs.getString("opt1");
				row[2] = rs.getString("opt2");
				row[3] = rs.getString("opt3");
				row[4] = rs.getString("opt4");
				row[5] = String.valueOf(rs.getInt("answer"));
				questions.add(row);
			}
			con.close();
		}
		catch(ClassNotFoundException ce){
			ce.printStackTrace();
		}
		catch(SQLException se){
			se.printStackTrace();
		}
	}
	void saveScore(){
		try{
			Class.forName(driverName);
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement ps = con.prepareStatement("INSERT INTO sr_score VALUES (?,?)");
			ps.setString(1, playerName);
			ps.setInt(2, score);
			ps.executeUpdate();
			ps.close();
			con.close();
		}
		catch(ClassNotFoundException ce){
			ce.printStackTrace();
		}
		catch(SQLException se){
			se.printStackTrace();
		}
	}
	void showLeaderboard(){
		try{
			Class.forName(driverName);
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("SELECT name, marks FROM sr_score ORDER BY marks DESC LIMIT 5");
			
			String text = "LEADERBOARD (Top 5)\n\n";
			int rank = 1;
			while(rs.next()){
				text = text + rank + ". " + rs.getString("name") + " - " + rs.getInt("marks") + "\n";
				rank++;
			}
			JOptionPane.showMessageDialog(this, text);
			con.close();
		}
		catch(ClassNotFoundException ce){
			ce.printStackTrace();
		}
		catch(SQLException se){
			se.printStackTrace();
		}
	}
	void showQuestion(int i){
		String row[] = questions.get(i);
		lblQuestion.setText((i + 1) + ". " + row[0]);
		r1.setText(row[1]);
		r2.setText(row[2]);
		r3.setText(row[3]);
		r4.setText(row[4]);
		group.clearSelection();
		
		if(i== questions.size() - 1)
			btnNext.setText("Finish");
	}
	public void actionPerformed(ActionEvent e){
		int chosen = 0;
		if(r1.isSelected())
			chosen = 1;
		else if(r2.isSelected())
			chosen = 2;
		else if(r3.isSelected())
			chosen = 3;
		else if(r4.isSelected())
			chosen = 4;
		if(chosen == 0){
			JOptionPane.showMessageDialog(this, "Please select an option");
			return;
		}
		String row[] = questions.get(current);
		int correct = Integer.parseInt(row[5]);
		if(chosen == correct){
			score++;
			review = review +"Q" + (current + 1) + ": Correct - " + row[correct] + "\n";
		}
		else{
			
			review = review + "Q" + (current + 1) + ": Wrong - You chose: " + row[chosen] + " | Correct: " + row[correct] + "\n";
		}
		current++;
		if(current < questions.size())
			showQuestion(current);
		else{
			JOptionPane.showMessageDialog(this, playerName + ", Quiz over! Your score: " + score + " / " + questions.size() + "\n\n" + review);
			btnNext.setEnabled(false);	
			
			saveScore();
			showLeaderboard();
		}
	}
	
	public static void main(String args[]){
		new QuizApp();
	}
}