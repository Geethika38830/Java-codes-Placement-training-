

import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg62
{
    public static void main(String[] args) throws java.lang.Exception
    {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter No :");
	int no=sc.nextInt();
	int s[]=new int[no];
	
	 s[0]=0;s[1]=1;
	for(int i=2;i<no;i++)
	{
	    if(i%2==0)
	    {
	        s[i]=s[i/2];
	        System.out.print("E : " + s[i]);
	    }
	    else
	    {
	    s[i]=s[(i-1)/2] + s[(i+1)/2];
	    System.out.println("Odd : " + s[i]);
    }
}
 System.out.print("index :");
 for(int idx=0;idx<no;idx++)
 System.out.print(idx + " ");
 System.out.println();
  System.out.print("Sequence :  ");
  for(int arr:s)
   System.out.print(arr + " ");
   }
   }



 
