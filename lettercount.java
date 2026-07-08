import java.util.*;
public class lettercount {

	static void count(String str,char ch) {
		int count=0;
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i)==ch) {
				count++;
			}
		}
		System.out.print(count);
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String str=sc.next();
		//sc.next();
		char ch=sc.next().charAt(0);
		count(str,ch);
	}
}