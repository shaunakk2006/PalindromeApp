/*
 *PalindromeApp.java
 *@author S
 *11/4/24
 */

 import javax.swing.JOptionPane;

 public class PalindromeApp{
	 public static void main(String args[]){
		 //variables
		 String word;

		 //declare and create objects
		 Palindrome myPalindrome = new Palindrome();
		 //get a word from the user
		 word = JOptionPane.showInputDialog(null,"Enter a word to see if it is a palindrome");
		 //send user input to instantiable class
		 myPalindrome.setWord(word);

		 //process
		 myPalindrome.compute();

        // get reversed word back from instantiable class
        word = myPalindrome.getWord();

        StringBuffer strb = new StringBuffer(word);
        strb.reverse();
        String revWord = strb.toString();

        // Compare the reversed word with the original word
        if (revWord.equals(word)) {
            JOptionPane.showMessageDialog(null, word + " is a palindrome");
        } else {
            JOptionPane.showMessageDialog(null, word + " is not a palindrome");
        }
    }
}