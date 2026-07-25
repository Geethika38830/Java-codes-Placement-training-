

import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg59
{
    public static void main(String[] args) throws java.lang.Exception
    {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter No :");
	int no=sc.nextInt();
	int n=1;
	boolean flag=false;
	while(true)
	{
	    int tnum=n*(n+1)/2;
	    System.out.print(tnum + " ");
	    if(tnum==no)
	    {
	        flag=true;
	        break;
	    }
	        else if(tnum>no)
	        {
	            break;
	        }
	        n++;
	        }
	        if(flag)
	        System.out.print("\n" + no + "can form Triangle");
	        else
	        System.out.print("\n" + no + "cant form Triangle");
}
}