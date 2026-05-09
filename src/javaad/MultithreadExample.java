package javaad;
import java.lang.Thread;
public class MultithreadExample extends Thread {
	public void run() {
		for(int i=1;i<5;i++) {
			System.out.println(i+" "+this.getName());
			
			try {
				Thread.sleep(1000);
			}
			catch(Exception e) {}
		}
	}
	public static void main(String[] args) { 
		
		MultithreadExample m=new MultithreadExample();
		MultithreadExample m1=new MultithreadExample();
		
		m.start();
		m1.start();
		
	}
}
