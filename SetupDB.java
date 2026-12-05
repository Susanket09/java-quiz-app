import java.sql.*;
public class SetupDB{
	public static void main(String args[]){
		String driverName = "org.sqlite.JDBC";
		String url = "jdbc:sqlite:quiz.db";
		String username = "";
		String password = "";
		try{
			Class.forName(driverName);
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			st.executeUpdate("CREATE TABLE IF NOT EXISTS sr_question (" + "id INTEGER PRIMARY KEY, q TEXT," + "opt1 TEXT, opt2 TEXT, opt3 TEXT, opt4 TEXT, answer INTGER)");
			st.executeUpdate("CREATE TABLE IF NOT EXISTS sr_score "+ "(name TEXT, marks INGTEGER)");
			
			System.out.println("Tables created");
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