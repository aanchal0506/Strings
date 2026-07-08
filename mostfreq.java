import java.util.*;
public class mostfreq{
    static void mostFreq(String str){
        HashMap<Character,Integer> letter=new HashMap<>();
        for(int i=0;i<str.length();i++){
            if(letter.containsKey(str.charAt(i))){
            letter.put(str.charAt(i),letter.get(str.charAt(i))+1);
            continue;
            }
            letter.put(str.charAt(i),1);
        }
        int max=0;
        char m=str.charAt(0);
        for(int i=0;i<str.length();i++){
            if(letter.get(str.charAt(i))>max){
                max=letter.get(str.charAt(i));
                m=str.charAt(i);
            }
        }
        System.out.print(m);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        mostFreq(str);
    }
}