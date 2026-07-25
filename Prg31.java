import java.util.Scanner;
class Prg31
{
public static void main(String args[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter No :"); 
int no=sc.nextInt();
int a=1;
for(int i=1;i<=no;i++)
{
for(int j=i+1;j<=no;j++)
{
System.out.print(a++ + " ");

}
System.out.println();
}
}
}