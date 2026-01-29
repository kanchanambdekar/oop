package Constructor;

public class Trainbooking {

	public static void main(String[] args) {
		Train t1 =new Train(302,"Koyna",150,"CST");
		Train t2= new Train(305,"latur",170,"Thane");
		System.out.println(t1.hashCode());
		System.out.println(t2.hashCode());

	}

}

