
public class Employee {
	
	private String name;
	private String position;
	private double salary;
	
	public Employee(String name, String position, double salary) {
		this.name = name;
		this.position = position;
		this.salary = salary;
		
	}
	
	public String getName() {
		return name;
		
	}
	
	public String getPosition() {
		return position;
	}
	
	public double getSalary() {
		return salary;
	}
	
	
	public void setName(String Name) {
		this.name = name;
	}
	
	public void setPosition(String position) {
		this.position = position;
	}
	
	public void setSalary(double Salary) {
		this.salary = salary;
	}
	
	
	public void display() {
		System.out.println("Name: " + name) ;
		System.out.println("Posotion : " + position);
		System.out.println("Salary: " + salary);
	}
	
	
	

}
