import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteEmployee {
	public static void delete() {
		
		try {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter Employee ID to delete: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			Connection connection = DBConnection.getConnection();
			
			String query = "DELETE from employees where id = ?";
			PreparedStatement ps = connection.prepareStatement(query);
			
			ps.setInt(1, id);
			
			int rows = ps.executeUpdate();
			
			if(rows > 0) {
				System.out.println("Employee Delete Successfully");
			}else {
				System.out.println("Employye not found");
			}
			
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
