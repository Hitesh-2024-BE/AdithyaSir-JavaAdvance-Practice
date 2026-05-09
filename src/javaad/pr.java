package javaad;

public class pr {
    int i=7,j;
    static int a=1;
	public static void main(String[] args) {
		int i=10;
		int a=34;
		System.out.println(i);
		//System.gc();
		System.out.println(i);
		pr ob=new pr();
		ob.hello(i);
		 pr.a vd = ob.new a();
		 vd.fas();
	}
		 void hello(int i) {
			System.out.println("dfdg"+i);
		System.out.println(this.i);
	}
		 static void fun() {
			 System.out.println(a);
		 }
class a{
	
	public void fas() {
		pr nb=new pr();
		System.out.println(this.a);
		System.out.println(pr.a);
	}
}
}
