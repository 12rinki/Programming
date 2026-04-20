package programming;

import java.util.Scanner;

public class NaturalNo {

	public static void main(String[] args) {
     int n , sum=0;
     System.out.println("Enter the No. of term");
     
     Scanner r=new Scanner(System.in);
     n=r.nextInt();
     
     for(int i=1;i<=n;i++) {
    	 
    	 sum=sum+i;
     }
	 System.out.print("Addition " + sum);

	}

}
