
import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg53
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc=new Scanner(System.in);
	    int no=sc.nextInt();
	    int sum=0,a=0,m=0;
	    m=no;
	    while(no>0)
	    {
	        a=no%10;
	        sum=sum+(a*a*a);
	        no=no/10;
	    }
	    if(sum==m)
	    System.out.println("Armstrong No");
	    else
	    System.out.println("Not Armstrong No");
	}
}