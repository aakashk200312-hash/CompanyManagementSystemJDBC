import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			System.out.println("----Employee Management System----");
			System.out.println("1. Add Employee");
			System.out.println("2. View Employee");
			System.out.println("3. Update Employee");
			System.out.println("4. Delete Employee");
			System.out.println("5. EXIT");
			
			System.out.println("Enter Choice: ");
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				AddEmployee.add();
				break;
				
			case 2:
				ViewEmployee.view();
				break;
				
			case 3:
				UpdateEmployee.update();
				break;
				
			case 4:
				DeleteEmployee.delete();
				break;
				
			case 5:
				System.out.println(0);
			
			default:
				System.out.println("Invalid Choice");
				
				
			}
		}
		
	}

}
