package svpcet;

public class Employee {
	String name;
	int age;
	String college;
	Employee(String name,int age, String college){
		this.name=name;
		this.age=age;
		this.college=college;
	}
	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(college);
	}
	public static void main(String[] args) {
		Employee e=new Employee("Siri",19,"SVPCET");
		e.display();
		Employee e1=new Employee("Thanu",19,"SVPCET");
		e1.display();
		Employee e2=new Employee("Pushpa",19,"SVPCET");
		e2.display();
	}
}
