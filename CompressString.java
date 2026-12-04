import java.util.*;
public class CompressString {

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
            String s1=sc.nextLine();
            int freq[]=new int[256];
            String result="";
           for(int i=0;i<s1.length();i++)
               {
                   freq[s1.charAt(i)]++;
               }
        for(int i=0;i<s1.length();i++)
            {
                if(freq[s1.charAt(i)]>0)
                {
                    result=result+s1.charAt(i);
                }
                if(freq[s1.charAt(i)]>1)
                {
                    result=result+freq[s1.charAt(i)];
                }
                freq[s1.charAt(i)]=0;
            }
        System.out.println(result);
        }
}

