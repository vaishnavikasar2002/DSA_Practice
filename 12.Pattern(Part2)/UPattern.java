public class UPattern {
 
    public static void pattern(int n ){

        // outer loop
        for(int i=1; i<=n; i++){
            // inner loop -stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            // space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();

        }
    }
    public static void main(String[] args) {
        pattern(4);
    }
}
