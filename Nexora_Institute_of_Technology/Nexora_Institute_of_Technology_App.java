package Nexora_Institute_of_Technology;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Nexora_Institute_of_Technology_App {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in); Map<Integer, Student> map = new HashMap<Integer, Student>();
		
		System.out.println("===========================================");
		System.out.println("            STUDENT MANAGEMENT");
		System.out.println("===========================================");
		
		while(true) {
		System.out.println("\n1. Register New Student");
		System.out.println("2. View All Students");
		System.out.println("3. Search Student");
		System.out.println("4. Pay Fees");
		System.out.println("5. Check Pending Fees");
		System.out.println("6. Payment History");
		System.out.println("7. Generate Receipt");
		System.out.println("8. Exit");
		System.out.println("\n===========================================");
		System.out.print("Enter your Choice : ");
		int press = sc.nextInt();
		
		if(press == 1) {
			
			System.out.print("\nSurname : "); String sname = sc.next();
			System.out.print("Name : "); String name = sc.next();
			System.out.print("Phone Number : "); long pNo = sc.nextLong();
			System.out.print("Alternate Phone Number : "); long altPNo = sc.nextLong();
			System.out.println("Select Courses --\n"); String course = null;
			System.out.println("1. Java");
			System.out.println("2. Python");
			System.out.println("3. PHP");
			System.out.println("4. C++");
			System.out.println("5. WebTech");
			while(true) {
			System.out.print("Enter your Choice : ");
			int enter = sc.nextInt();
			if(enter == 1) {
				course = "Java Programming"; break;
			}
			else if(enter == 2) {
				course = "Python"; break;
			}
			else if(enter == 3) {
				course = "PHP"; break;
			}
			else if(enter == 4) {
				course = "C++"; break;
			}
			else if(enter == 5) {
				course = "WebTech"; break;
			}
			else
				System.out.println("Invalid Input");
			}
			int id = 101;
			if(!map.isEmpty()) {
			id = map.size() + 101;
			}
			Student st = new Student(id, name+" "+sname, pNo, altPNo, course, 20000);
			map.put(id, st);
			System.out.println("\nStudent Registered Successfully!!!\n");
			
			System.out.println("Student ID : "+map.get(id).getId());
			System.out.println("Name : "+map.get(id).getName());
			System.out.println("Course : "+map.get(id).getCourse());
			System.out.println("Paid Fee : "+map.get(id).getFeePaid());
			System.out.println("Total Fee : "+map.get(id).getTotalFee());
			
			
		}else if(press == 2) {
			
			System.out.println("\n===========================================");
			System.out.println("             All Student Details");
			System.out.println("===========================================\n");
			
			if(map.isEmpty())
				System.out.println("No Students are Enrolled yet!!!");
			else {
				for(int a : map.keySet()) {
					
					System.out.println("ID : "+map.get(a).id);
					System.out.println("Name : "+map.get(a).getName());
					System.out.println("Phone Number : "+map.get(a).getPhoneNo());
					System.out.println("Alternate Phone Number : "+map.get(a).getAltPhoneNo());
					System.out.println("Course : "+map.get(a).getCourse());
					System.out.println("Fee Paid : "+map.get(a).feePaid);
					System.out.println("Total Fee : "+map.get(a).totalFee);
					System.out.println("-------------------------------------------\n");
					
				}
			}
			
			
		}else if(press == 3) {
			// search logic
		}else if(press == 4) {
			// pay fee logic
		}else if(press == 5) {
			// checking fee status logic
		}else if(press == 6) {
			// payment history logic
		}else if(press == 7) {
			// receipt generator logic
		}else if(press == 8) {
			System.out.println("Thank you for visiting.");
			break;
		}else
			System.out.println("Invalid Input");
		
		}
		
	}

}
