import java.util.*;
public class removespace{
    static void removespace(String str){
        String fstr=str.replace(" ","");
        System.out.println(fstr);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str= sc.nextLine();
        removespace(str);
    }
}