public class NumberPattern {
    
    public static void Number(int n) {
        // outerloop
        
        for(int i=1; i<=n; i++){
            // inner loop
            for(int j=1; j<=n-i;j++){
                System.out.print(" ");
            }
            // star
            for(int j=1; j<=i;j++){
                System.out.print(j+" ");
                
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Number(5);
    }
}
