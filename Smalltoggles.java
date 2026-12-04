import java.util.*;
public class Smalltoggles {
    
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
            String s1=sc.nextLine();
            char ch=sc.next().charAt(0);
        String result="";
            for(int i=0;i<s1.length();i++)
                {
                    if(s1.charAt(i)==ch)
                    {
                        if(Character.isLowerCase(ch))
                        {
                            result=result+Character.toUpperCase(ch);
                        }
                        else if(Character.isUpperCase(ch))
                        {
                            result=result+Character.toLowerCase(ch);
                        }
                        
                    }
                    else{
                            result=result+s1.charAt(i);
                        }
                }
           System.out.println(result);
        
        }
}

