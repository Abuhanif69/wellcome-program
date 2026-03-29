// Design and implement a Java program that will do the following operations on this string
// "Welcome! This is COSC102 Course":
// a. convert all alphabets to capital letters and print out the result;
// b. convert all alphabets to lower-case letters and print out the result; and
// c. print out the length of the string.
// d. print out the index of Course.

public class WellcomePro {
    public static void main(String[] args) {
        String wellcome = "Wellcome! This is COSC102 Course";
        String capital;
        String small;
        int lenth;
        int idx;
        capital = wellcome.toUpperCase();
        small = wellcome.toLowerCase();
        lenth = wellcome.length();
        idx = wellcome.indexOf("Course");
        System.out.println(capital);
        System.out.println(small);
        System.out.println(lenth);
        System.out.println(idx);
    }
}