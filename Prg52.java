
import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg52
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc=new Scanner(System.in);
	    int no=sc.nextInt();
	    int flag=0;
	    for(int i=2;i<no;i++)
	    {
	        if(no%i==0)
	        {
	            flag=1;
	            break;
	        }
	        else
	        {
	            flag=0;
	        }
	    }
	    if(flag==0)
	    System.out.println("Prime No");
	    else
	       System.out.println(" NotPrime No");
	}
	    }
