package javaad;

import java.util.Scanner;

class Person{
	String name;
	int age;
	public void showPerson(String name,int age) {
		this.name=name;
		this.age=age;
		System.out.println("Name: "+name+"\n"+"Age: "+age);
	}
}
class Student extends Person{
	public void showStudent() {
		System.out.println("Studying");
	}
}
class Teacher extends Person{
	public void showTeacher(){
		System.out.println("Teaching");
	}
}
public class a3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Student obj=new Student();
		System.out.print("Enter student name: ");
        String studentName = sc.nextLine();
        System.out.print("Enter student age: ");
        int studentAge = sc.nextInt();
        sc.nextLine(); 
        System.out.println();
		obj.showPerson(studentName,studentAge);
		obj.showStudent();
		System.out.println();
		System.out.print("Enter teacher name: ");
        String teacherName = sc.nextLine();
        System.out.print("Enter teacher age: ");
        int teacherAge = sc.nextInt();
        sc.nextLine(); 
        System.out.println();
		Teacher ob=new Teacher();
		ob.showPerson(teacherName,teacherAge);
		ob.showTeacher();
	}

}
