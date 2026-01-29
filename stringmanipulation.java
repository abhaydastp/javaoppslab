import java.util.*;

class stringmanipulation {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        String a, b, c;

        System.out.print("Enter string: ");
        a = s.next();

        System.out.print("Enter another string: ");
        b = s.next();

        c = a + " " + b;   // add space

        System.out.println("Length of 1st String: " + a.length());
        System.out.println("Length of 2nd String: " + b.length());
        System.out.println("Concatenation of strings: " + c);

        if (c.length() > 5) {
            System.out.println("Character at position 5 of " + c + " : " + c.charAt(5));
        } else {
            System.out.println("String too short to get character at position 5");
        }

        System.out.println("Comparison of strings: " + a.compareTo(b));
        System.out.println("Ends with 'r': " + c.endsWith("r"));
        System.out.println("Conversion to Uppercase: " + c.toUpperCase());
        System.out.println("Conversion to Lowercase: " + c.toLowerCase());
    }
}

