import java.util.Scanner;
class Prg16
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter No : ");
int no=sc.nextInt();
for(int i=1;i<=no;i=i+3)
{
System.out.print(i + " ");
}
}
}