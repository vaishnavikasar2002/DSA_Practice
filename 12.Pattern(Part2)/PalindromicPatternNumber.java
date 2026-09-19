public class PalindromicPatternNumber {
    
    public static void PalindromicPatternWithNumber(int n){

        // outerlopp
        for(int i=1;i<=n;i++){

            // innerloop
            // spaces

            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            
            // number 
            // descending 
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }

            // ascending 
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        PalindromicPatternWithNumber(5);

    }
}
