import java.util.*;
public class Movehashtofront{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String result="";
        String result1="";
        for(int i=0;i<s.length();i++)
            {
                if(s.charAt(i)=='#')
                {
                    result=result+s.charAt(i);
                }
                else{
                   result1=result1+s.charAt(i); 
                }
            }
        System.out.println(result+result1);
    }
}