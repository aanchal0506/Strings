import java.util.*;
public class count_consonants{
    static void count(String str){
        int count_a=0,count_n=0,count_s=0;
        for(int i=0;i<str.length();i++){
            if(Character.isDigit(str.charAt(i))){
                count_n++;
            }
            else if(Character.isLetter(str.charAt(i))){
                count_a++;
            }
            else{
                count_s++;
            }
        }
        System.out.println("Number: "+count_n+" Letter :"+count_a+" Special :"+count_s);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str=sc.next();
        count(str);
    }
}