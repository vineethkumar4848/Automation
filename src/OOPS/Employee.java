package OOPS;

public class Employee {
	String Ename;
	int EmpId;
	String Ejob;
	int Esal;
	
	Employee(String Ename,int EmpId, String Ejob, int Esal)
	{
		this.Ename = Ename;
		this.EmpId = EmpId;
		this.Ejob = Ejob;
		this.Esal = Esal;
	}
	void Display() {
		System.out.println("\nEmployee Name is" + " "+ Ename);
		System.out.println("\nEmployee Id is" + " " + EmpId);
		System.out.println("\nEmployee Job is" + " " + Ejob);
		System.out.println("\nEmployee salary is" + " " + Esal);
	}
	
	void show() {
		System.out.println("\nNext Employee Data is");
	}
	public static void main(String[] args) {
		Employee Emp1 = new Employee("VINEETH", 8251, "Associate Software", 450000);
		Emp1.Display();
		Emp1.show();
		
		Employee Emp2 = new Employee("PAVEN", 8254, "SoftwareEngineer", 500000);
		Emp2.Display();
		Emp2.show();
		
		Employee Emp3 = new Employee("RAJESWARI", 8251, "Associate Software", 450000);
		Emp3.Display();
		Emp3.show();
	}

}
