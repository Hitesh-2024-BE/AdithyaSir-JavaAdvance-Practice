package javaad;

import java.util.ArrayList;

class Employees{
	int id;
	String name;
	
	public Employees(int id,String name) {
		this.id=id;
		this.name=name;
	}

}
public class c6 {

	public static void main(String[] args) {
		ArrayList<Employees> employee = new ArrayList <Employees>(); 
		
		Employees obj=new Employees(1,"Hitesh");
		employee.add(obj);
		Employees obj1=new Employees(2,"Ram");
		employee.add(obj1);
		Employees obj2=new Employees(8,"Tom");
		employee.add(obj2);
		
		for(int i=0;i<employee.size();i++) {
			 Employees emp =  employee.get(i);
		if(emp.id%2==0) {
			System.out.println(emp.name);
		}
		}
	}

}
