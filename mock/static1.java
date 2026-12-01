package mock;

public class static1{
	
	static void m1(String stud) {
		System.out.println("exicutes m1 login");
	}
	void m2(String stud) {
		System.out.println("exicutes m2 login");
	}
	static void m3() {
		System.out.println("exicutes m3 login");
	}



public static void main(String [] args) {
	static1 s=new static1();
	s.m2("hi");
  }
	
}
