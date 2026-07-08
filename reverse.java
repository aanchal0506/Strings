import java.util.*;
public class reverse{
    static void reverse(String str){
        char ch[]=str.toCharArray();
        for(int i=str.length()-1;i>=0;i--){
            System.out.print(ch[i]);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        reverse(str);
    }
}