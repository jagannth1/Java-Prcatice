package codingChallange.com;

class Student {
	int id;
	String name;
	String course;
    int fees;
    


void display() {
	System.out.println(id);
	System.out.println(name);
	System.out.println(course);
	System.out.println(fees);
}}
public class Day1 {

	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student();
		
		s1.id = 1;
		s1.name = "Jagannath";
		s1.course = "JFS";
		s1.fees = 30000;
			
		s2.id = 2;
		s2.name = "Sai";
		s2.course = "DS";
		s2.fees = 80000;
		
		
		
		s1.display();
		
		System.out.println("****************");

		s2.display();
	}
}


	


