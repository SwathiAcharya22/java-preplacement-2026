public class p4 {
    public static void main(String[] args) {
        int n = 5;

        for (int i = n; i >= 1; i--) {

            for (char ch = 'A'; ch < 'A' + i; ch++) {
                System.out.print(ch);
            }

            int spaces = 2 * (n - i) - 1;
            if (i == n) spaces = 0;

            for (int j = 0; j < spaces; j++) {
                System.out.print(" ");
            }

            for (char ch = (char) ('A' + i - 1); ch >= 'A'; ch--) {
                if (i == n && ch == (char) ('A' + i - 1)) {
                    continue; 
                }
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}