import java.util.Scanner;
class Prg45
{
public static void main(String args[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter No :"); 
int no=sc.nextInt();
int[][] matrix=new int[no][no];
int num=1;
for(int r=0;r<(no+1)/2;r++)
{
for(int c=r;c<no-r;c++)
{
matrix[r][c] = num++;

for(int c=r-1;c<no-r;c++)
{
matrix[c][no-r-1] = num++;
}
}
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