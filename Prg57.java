

import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg57
{
    public static void main(String[] args) throws java.lang.Exception
    {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter First term :");
	int ft=sc.nextInt();
	System.out.print("Enter Common diff :");
	int d=sc.nextInt();
	System.out.print("Enter No of term :");
	int no=sc.nextInt();
	int term=0;
	for(int i=1;i<no;i++)
	{
	    term=ft+i*d;
	    System.out.print(term + " ");
	}
    }
	}