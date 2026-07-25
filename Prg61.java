

import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg61
{
    public static void main(String[] args) throws java.lang.Exception
    {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter No :");
	int no=sc.nextInt();
	int p[]=new int[no];
	if(no>2)
	{
	    p[0]=1;p[1]=1;p[2]=1;
	}
	for(int i=3;i<no;i++)
	{
	    p[i]=p[i-2]+p[i-3];
	}
	for(int arr:p)
	System.out.print(arr + " ");
    }
	}