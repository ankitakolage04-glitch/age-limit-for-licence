import java.util.Scanner;

public class age {
	
	void getage() {
		Scanner var=new Scanner(System.in);
		System.out.println("Enter the age");
		int age1=var.nextInt();
		int age2=18-age1;
		
		if(age1>75) {
			System.out.println("He is age bar.Not eligible for licence");
		}
		else if(age1>=18) {
			System.out.println("He is eligible");
		}
		else {
			System.out.println("wait for"+ age2 +"year for licence");
		}
		
		
	}

}
