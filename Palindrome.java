/*
 * Palindrome.java
 * @author S
 * 11/4/24
 */

public class Palindrome {
    // declare variables
    private String word;
    // declare and create StringBuffer
    private StringBuffer strb = new StringBuffer();

    // constructor
    public Palindrome() {
        word = new String();
        strb = new StringBuffer();
    }

    // setters one for every input
    public void setWord(String word) {
        this.word = word;
    }

    // getters
    public String getWord() {
        return word;
    }

    // compute - process
    public void compute() {
        // calculate length of string
        int len = word.length();
        // loop to traverse the string from end to start
        for (int i = len - 1; i >= 0; i--) {
            // append each letter to the StringBuffer in turn
            strb.append(word.charAt(i));
        }
        // use toString to convert StringBuffer back to a string
        word = strb.toString();
    }
}







