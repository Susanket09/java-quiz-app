import java.sql.*;
class ResetScores{
	public static void main(String args[]){
		String driverName = "org.sqlite.JDBC";
		String url = "jdbc:sqlite:quiz.db";
		String username = "";
		String password = "";
		try{
			Class.forName(driverName);
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			int total = st.executeUpdate("DELETE FROM sr_score");
			System.out.println(total + " scores deleted");
			con.close();
		}
		catch(ClassNotFoundException ce){
			ce.printStackTrace();
		}
		catch(SQLException se){
			se.printStackTrace();
		}
	}
}