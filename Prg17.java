import java.util.Scanner;
class Prg17
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter No : ");
int no=sc.nextInt();
int i,j;
for(i=1,j=1;i<=no && j<=no ;i=i+2 ,j=j+3)
{
System.out.println("i is : " + i + " -j is : " + j);
}
}
}