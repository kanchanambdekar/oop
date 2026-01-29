package Constructor;

public class Employee {
	int id;
	double salary;
	String name;
	long MobileNO;
	
	Employee(int id,double salary,String name,long mobileNo){
		id = 1;
		salary = 8000;
		name = "kanchan";
		mobileNo = 908876654L;
		
	}
      void displayinfo() {
    	  System.out.println("Employee Id "+" " +1);
    	  System.out.println("Employee salary"+" "+ 8000);
    	  System.out.println("Employee Name"+" "+ "Kanchan");
    	  System.out.println("Empoyee mobileNO"+" "+ 908876654);
    	  
      }
      
	

}
