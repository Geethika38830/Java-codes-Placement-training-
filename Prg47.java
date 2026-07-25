
import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg48
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc=new Scanner(System.in);
	    int no=sc.nextInt();
	    int fact=1;
	    for(int i=1;i<=no;i++)
	    {
	        fact=fact*i;
	    }
	    System.out.println("Factorial Value is : " + fact);
	}
}
