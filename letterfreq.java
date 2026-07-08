import java.util.*;
public class letterfreq{
    static void letterfreq(String str){
        Map<Character,Integer> letter=new HashMap<>();
        for(int i=0;i<str.length();i++){
            if(letter.containsKey(str.charAt(i))){
                letter.put(str.charAt(i),letter.get(str.charAt(i))+1);
                continue;
            }
            letter.put(str.charAt(i),1);
        }
        System.out.println(letter);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        letterfreq(str);
    }
}