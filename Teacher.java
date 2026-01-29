package Constructor;

public class Teacher {
   int teacherid;
   String name;
   String subject;
   double salary;
   long mobileno;
   
   Teacher(int teacherid,String name,String subject,double salary,long mobileno){
	   this.teacherid=01;
	   this.name="kanchan";
	   this.subject="History";
	   this.salary=90000;
	   this.mobileno=9011225432l;
   }
	void display()	{
		System.out.println("Teacher info");
		System.out.println("Teacher id"+" "+ 01);
		System.out.println("Teacher Nmae is"+" "+ "kanchan");
		System.out.println("Teacher special subject"+" "+ "History");
		System.out.println("Teacher salary"+" "+ 90000);
		System.out.println("Teacher mobile no"+" "+ 90112254321l);
		
	}
}
