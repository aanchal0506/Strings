import java.util.*;
public class countwords{
    static void count(String str){
        String newstr[]=str.split(" ");
        System.out.println(newstr.length);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine();
        count(str);
    }
}