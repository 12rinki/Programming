package programming;

import java.util.Scanner;

public class OddNo {

	public static void main(String[] args) {
      int n;
      System.out.println("Enter the No of term");
      Scanner r= new Scanner  (System.in);
      n=r.nextInt();
       
      for(int i=1;i<=n;i++) {
      if(i%2==1) {
    	  System.out.println(i);
      }
      }
	}

}
