import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.Connection;

public class AddEmployee {
	public static void add() {
		try {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Position: ");
		String position = sc.nextLine();
		
		System.out.println("Enter Salary");
		double salary = sc.nextDouble();
		sc.nextLine();
		
		Connection connection = DBConnection.getConnection();
		String query  = "INSERT INTO employees(name, position, salary) VALUES(?, ?, ?)";
		PreparedStatement ps = connection.prepareStatement(query); 
		
		ps.setString(1, name);
		ps.setString(2, position);
		ps.setDouble(3, salary);
		
		ps.executeUpdate();
		System.out.println("Employee Added Successfully");
	
		
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
