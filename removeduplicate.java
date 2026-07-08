import java.util.*;
public class removeduplicate{
    static void removeduplicate(String str){
       HashSet<Character> letter=new HashSet<>();
       String d="";
       for(int i=0;i<str.length();i++){
        if(letter.contains(str.charAt(i))){
            continue;
        }
        letter.add(str.charAt(i));
        d=d+str.charAt(i);
       }
       System.out.print(d);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        removeduplicate(str);
    }
}