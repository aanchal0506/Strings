import java.util.*;
public class togglecase {
	static void toggle(String str) {
		for(int i=0; i<str.length(); i++) {
			if(Character.isUpperCase(str.charAt(i))) {
				char c=str.charAt(i);
				System.out.print((char)(c+32));
			}
			else {
				char c=str.charAt(i);
				System.out.print((char)(c-32));
			}
		}
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String str=sc.next();
		toggle(str);
	}
}