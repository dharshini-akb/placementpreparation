import java.util.*;
public class Borrowfunctions {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
            int n1=sc.nextInt();
            int n2=sc.nextInt();
            int count=0;
        if(n1<n2)
        {
            int temp=n1;
            n1=n2;
            n2=temp;
        }
        while(n1>0||n2>0)  {
             int a=n1%10;
             int b=n2%10;
            if(a<b)
            {
                count=count+1;
                n1=n1/10-1;
                
            }
            else
            {
                n1=n1/10;
            }
            n2=n2/10;
            
        }
        System.out.print(count);
        }
}