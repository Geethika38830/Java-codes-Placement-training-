
import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;
class Prg54
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc=new Scanner(System.in);

        int no, temp, digit, sum, digits;

        for (no = 100; no <= 99999; no++) {

            temp = no;
            digits = String.valueOf(no).length();
            sum = 0;

            while (temp > 0) {
                digit = temp % 10;
                sum += (int) Math.pow(digit, digits);
                temp = temp / 10;
            }

            if (sum == no) {
                System.out.println(no);
            }
        }