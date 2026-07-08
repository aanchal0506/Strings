import java.util.*;
public class lowertoupper{
    static void CaseChange(String str){
        int n=str.length();
        //char c="";
        for(int i=0;i<n;i++){
            char a=str.charAt(i);
            char c=(char) (a-32);
            System.out.print(c);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        CaseChange(str);
    }
}