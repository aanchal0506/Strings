import java.util.*;
public class FirstRepeating{
    static void firstRepeating(String str){
        HashMap<Character,Integer> letter= new HashMap<>();
        for(int i=0;i<str.length();i++){
            if(letter.containsKey(str.charAt(i))){
                letter.put(str.charAt(i),letter.get(str.charAt(i))+1);
                continue;
            }
            letter.put(str.charAt(i),1);
        }
        for(int i=0;i<str.length();i++){
            if(letter.get(str.charAt(i))>1){
                System.out.print(str.charAt(i));
                break;
            }
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        firstRepeating(str);
    }
}