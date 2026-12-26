package coreJavaAlgorithms;

public class Palindrome {
	
	/**
	 * Checks whether the given text is a palindrome using a two-pointer scan
	 * in O(n) time and O(1) space, ignoring case and non-alphanumeric characters.
	 *
	 * @param text the input string to evaluate
	 * @return {@code true} if the alphanumeric characters form a palindrome, {@code false} otherwise
	 * @throws NullPointerException if {@code text} is {@code null}
	 */
	public static boolean isPalindrome(String text) {
		
		if ((text == null) ) {
			throw new NullPointerException("The text cannot be null!");
		}
		
		int left = 0;
		int right = text.length()-1;
		
		while ((left < right)) {
			
			while ((left < right) && (! Character.isLetterOrDigit(text.charAt(left)))) {
				left++;
			}
			
			while ((left < right) && (! Character.isLetterOrDigit(text.charAt(right)))) {
				right--;
			}
			
			if (left < right) {
				if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) {
					return false;
				}
			}
			
			left++;
			right--;
		}
		
		return true;
	}
}
