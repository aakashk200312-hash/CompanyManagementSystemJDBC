import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateEmployee {
	public static void update() {
		try {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter ID to Update: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter Salary to Update ");
			double salary = sc.nextDouble();
			
			Connection connection = DBConnection.getConnection();
			
			String query = "UPDATE employees SET salary = ? where id = ?";
			PreparedStatement ps = connection.prepareStatement(query);
			
			ps.setDouble(1, salary);
			ps.setInt(2, id);
			
			int rows = ps.executeUpdate();
			
			if(rows > 0) {
				System.out.println("Employee updated Successfully");
			}else {
				System.out.println("Employee not found");
					
				}

			}catch(Exception e) {
				System.out.println(e.getMessage());
			
		}
	}

}
