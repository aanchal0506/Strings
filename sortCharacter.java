import java.util.*;
public class sortCharacter{
    static void sortcharacter(String str){
        char ch[]=str.toCharArray();
        Arrays.sort(ch);
        for(int i=0;i<str.length();i++){
            System.out.print(ch[i]+"");
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        sortcharacter(str);
    }
}