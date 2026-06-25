package src;

import java.util.Scanner;

import practice_DAO_interface.student;
import practice_DAO_pattern.StudentManagement;
import practice_DAO_pattern.implement.studentimplement;

public class main {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		StudentManagement s = new StudentManagement();
		student s1 = new studentimplement();
		System.out.println("enter the name");
		s.setName( sc.next());
		System.out.println("enter the standard");
		s.setStandard( sc.nextInt());
		System.out.println("enter the email");
		s.setEmail( sc.next());
		
		 s1.studentdata(s);
		
		
		
		

	}

}
