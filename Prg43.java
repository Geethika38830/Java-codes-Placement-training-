import java.util.Scanner;
class Prg43
{
public static void main(String args[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter No :"); 
int no=sc.nextInt();
int[][] matrix=new int[no][no];
for(int i=0;i<no;i++)
{
for(int j=0;j<no;j++)
{
System.out.print(matrix[i][j]+ "\t");
}
System.out.println("\n");
}
}
}