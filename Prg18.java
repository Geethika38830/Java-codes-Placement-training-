import java.util.Scanner;
class Prg18
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter No : ");
int no=sc.nextInt();
System.out.print("Enter Table : ");
int table=sc.nextInt();
int i;
for(i=1 ;i<=no ;i++)
{
System.out.println(i+" * " + table + " = " + (i*table));
}
}
}