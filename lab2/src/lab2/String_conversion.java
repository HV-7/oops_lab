package lab2;
import java.util.Scanner;
public class String_conversion
{
	  public static void main(String args[]) 
	  {
			    Scanner obj = new Scanner(System.in);
			    String r = obj.nextLine();
			    System.out.println(r.charAt(1));
			    System.out.println(r.length());
			    System.out.println(r.toUpperCase());
			    System.out.println(r.toLowerCase());
	  }
}

