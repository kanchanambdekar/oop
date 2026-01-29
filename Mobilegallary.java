package Constructor;

public class Mobilegallary {

	public static void main(String[] args) {
		Mobile m1 =new Mobile("samsung","f15",15000);
		Mobile m2= new Mobile("Apple","13promax",90000);
		System.out.println(m1.hashCode());
		System.out.println(m2.hashCode());
				

	}

}
