import java.util.*;
public class palindrome{
    static String reverse(String str){
        char ch[]=str.toCharArray();
        String r="";
        for(int i=str.length()-1;i>=0;i--){
            r=r+ch[i];
        }
        return r;
    }
    static boolean palindrome(String str){
        String r=reverse(str);
        if(r.equals(str)){
            return true;
        }
        return false;
    }
    public static void Main(String args[]){
        Scanner sc= new Scanner(System.in);
        String str=sc.next();
        System.out.print(palindrome(str));
    }
}