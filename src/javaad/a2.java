package javaad;
class Vehicle{
	public void start() {
	System.out.println("Ignite");	
	}
}
class Car extends Vehicle{
	public void drive() {
		System.out.println("Start Driving");
	}
}
class SportsCar extends Car {
	public void turbo() {
		System.out.println("Turbo on");
	}
}
public class a2 {

	public static void main(String[] args) {
		SportsCar obj = new SportsCar();
		obj.start();
		obj.drive();
		obj.turbo();
	}

}
