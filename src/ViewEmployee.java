import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewEmployee {
	public static void view() {
		try {
			Connection connection = DBConnection.getConnection();
			
			String query = "Select * from employees";
			Statement statement = connection.createStatement();
			
			ResultSet rs = statement.executeQuery(query);
			
			while(rs.next()) {
				System.out.println(
						rs.getInt("id") + " | " +
						rs.getString("name") + " | " + 
				        rs.getString("position")  + " |" +
				        rs.getDouble("salary")
				);
				
			}
			
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}
