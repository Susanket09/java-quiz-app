import java.sql.*;
class InsertQuestions{
	public static void main(String args[]){
		String driverName = "org.sqlite.JDBC";
		String url = "jdbc:sqlite:quiz.db";
		String username = "";
		String password = "";
		
		String data[][] = {
			{"Which keyword is used to inherit a class in Java?", "this", "extends", "implements", "super", "2"},
			{"Which package contains Swing classes?", "java.awt", "java.sql", "javax.swing", "java.io", "3"},
			{"Which method runs a SELECT query in JDBC?", "executeQuery", "executeUpdate", "execute", "run", "1"},
			{"Which interface holds the rows returned by SELECT?", "Statement", "Connection", "ResultSet", "Driver", "3"},
			{"Which class creates a JDBC connection?", "DriverManager", "Class", "Thread", "Object", "1"}
		};
		try{
			Class.forName(driverName);
			Connection con = DriverManager.getConnection(url,username,password);
			Statement st = con.createStatement();
			st.executeUpdate("DELETE FROM sr_question");
			PreparedStatement ps = con.prepareStatement(
				"INSERT INTO sr_question VALUES (?,?,?,?,?,?,?)");
			for(int i = 0; i < data.length; i++){
				ps.setInt(1, i + 1);
				ps.setString(2, data[i][0]);
				ps.setString(3, data[i][1]);
				ps.setString(4, data[i][2]);
				ps.setString(5, data[i][3]);
				ps.setString(6, data[i][4]);
				ps.setInt(7, Integer.parseInt(data[i][5]));
				ps.executeUpdate();
			}
			System.out.println("Questions inserted");
			ResultSet rs = st.executeQuery("SELECT * FROM sr_question");
			while(rs.next()){
				System.out.println(rs.getInt("id") + ". " + rs.getString("q"));
				System.out.println("   1) " + rs.getString("opt1")
					+ "  2) " + rs.getString("opt2")
					+ "  3) " + rs.getString("opt3")
					+ "  4) " + rs.getString("opt4")
					+ "  | Answer: " + rs.getInt("answer"));
			}
			con.close();
		}
		catch(ClassNotFoundException ob){
			ob.printStackTrace();
		}
		catch(SQLException se){
			se.printStackTrace();
		}
	}
}