import java.util.Scanner;
class Prg37
{
public static void main(String args[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter No :"); 
int no=sc.nextInt();
for(int i=no;i>=1;i--)
{
for(int j=i;j>=1;j++);
{
System.out.print(i + " ");

}
System.out.println();
}
}
}