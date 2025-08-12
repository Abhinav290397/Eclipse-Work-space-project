package switchTo_different_Window;

public class reverseString {

	public static void main(String[] args) {
		String original="12345";
		String reverse="";
		for(int i=original.length()-1;i>=0;i--) {
			reverse+=original.charAt(i);
		}
		System.out.println(original);
		System.out.println(reverse);
	}
	
}
