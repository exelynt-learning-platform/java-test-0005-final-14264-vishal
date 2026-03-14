public class NumberPattern {

    public static void main(String[] args) {

        int n = 5;        // number of rows
        int value = 1;    // starting number

        // loop for each row
        for (int i = 1; i <= n; i++) {

            // print numbers for the current row
            for (int j = 1; j <= i; j++) {
                System.out.print(value);
                
                // add space only between numbers
                if (j < i) {
                    System.out.print(" ");
                }

                value++;
            }

            // move to next line after each row
            System.out.println();
        }
    }
}