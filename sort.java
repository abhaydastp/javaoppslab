import java.util.*;

class sort {
    public static void main(String args[]) {
        int n, i, j;
        String temp;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of strings");
        n = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.println("Enter the strings");
        String input = sc.nextLine();

        // Split input into words
        String[] str = input.split("\\s+");

        // Ensure no null values
        if (str.length < n) {
            System.out.println("Error: not enough strings entered");
            return;
        }

        // Sorting
        for (i = 0; i < n; i++) {
            for (j = i + 1; j < n; j++) {
                if (str[i].compareTo(str[j]) > 0) {
                    temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                }
            }
        }

        System.out.println("Sorted Strings:");
        for (i = 0; i < n; i++) {
            System.out.println(str[i]);
        }
    }
}

