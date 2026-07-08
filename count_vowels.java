import java.util.*;
public class count_vowels{
    static void Count(String str){
        char [] ch=str.toCharArray();
        int count=0;
        for(int i=0;i<str.length();i++){
            if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u' || ch[i]=='A' || ch[i]=='E' || ch[i]=='I' || ch[i]=='O' || ch[i]=='U'){
                count++;
            }
        }
        System.out.print(count);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        Count(str);
    }
}