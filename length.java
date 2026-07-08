import java.util.*;
public class length{
    static void Length(String str){
        char ch[]=str.toCharArray();
        int count=0;
        for(char val:ch){
            count++;
        }
        System.out.println(count);

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        Length(str);
    }
}