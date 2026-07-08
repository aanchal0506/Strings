import java.util.*;
public class uppertolower{
    static void uppertolower(String str){
        for(int i=0;i<str.length();i++){
            char c=(char)(str.charAt(i)+32);
            System.out.print(c);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        uppertolower(str);
    }
    
}