

import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg55
{
	public static void main (String[] args) throws java.lang.Exception
	{for(int no=100;no<100000;no++) {
	    int sum=0,m = no;
	    String str = String.valueOf(no);
	    while(m>0){
	        int a=m%10;
	        sum += (int)Math.pow(a,str.length());
	        m/=10;
	    }
	    if(sum==no) {
	        System.out.println("Armstrong:" + no);
	    }
	    }
	    }
	}