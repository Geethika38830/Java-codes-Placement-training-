import java.util.Scanner;
class Prg39
{
public static void main(String args[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter No :"); 
int no=sc.nextInt();
for(int i=0;i<no;i++)
{
for(int j=no;j>=no;j--)
{
System.out.print(j + " ");

}
System.out.println();
}
}
}