public class PracticeSession7 {
    
// Assignment QS 2

    // public static boolean isEven(int n){
    //     if(n%2==1)
    //         return false; //odd no
    //     else
    //         return true; //even no 
    // }

    // public static void main(String[] args) {;

    //     boolean result = isEven(40); //true

    //     System.out.println(result);
    // }

// ----------------------------------------------------------------------------------
    
//QS 3 sum of digits of number ex 517 = 13
    
    //  public static int sumOfDigits(int n){
    //     int sum = 0;
    //     while(n > 0) {
    //         int digit = n % 10;
    //         sum += digit;
    //         n = n / 10;
    //     }
    //     return sum;        
    // }
    
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);

    //     int n = sc.nextInt();

    //     int sum = sumOfDigits(n);

    //     System.out.println(sum);
    //     sc.close(); 
    // }

// -------------------------------------------------------------------------------------------------------------------------------
    
//Assignment QS3 how to get reverse digits of number ex 517 = 715

    //  public static int sumOfReverse(int n){
    //     int rev = 0;
    //     while(n>0) {
    //         int lastDigit = n%10;
    //         rev=rev*10+lastDigit;
    //         n=n/10;//delete last digit
    //     }
    //     return rev;   
    // }
    
    // public static boolean checkPallindrome(int num){
    //     int reversedNum= sumOfReverse(num);

    //     if(reversedNum == num){
    //          return true;
    //     }else {
    //         return false;
    //     }
    // }
    // public static void main(String[] args) {
    //     boolean ans = checkPallindrome(121);
    //     System.out.println(ans); 
    // }

// -------------------------------------------------------------------------------------------------------------------------------

//QS check palindrome number ex 121 = palindrome , 123 = not palindrome
   
    //   public static int sumOfReverse(int n){
    //     int rev = 0;
    //     while(n>0) {
    //         int digit = n%10;
    //         rev=rev*10+digit;
    //         n=n/10;
    //     }
    //     return rev;   
    // }
    
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);

    //     int n = sc.nextInt();

    //     int rev = sumOfReverse(n);

    //     if(n == rev){
    //         System.out.println("Palindrome");
    //     }else{
    //         System.out.println("not Palindrome");
    //     }
    //     sc.close(); 
    // }

// ------------------------------------------------------------------------------------------------------------------------------

// Assignment Q5
    public static int lastDigit(int n) {
        int sum =0;
        while ( n > 0) {
            int lastDigit = n % 10; //last digit
            n = n / 10; //delete last digit
            sum = sum +  lastDigit;// add this digit to sum
        }
        return sum;
    }

    public static void main(String[] args) {

        int ans = lastDigit(1234);
        System.out.println(ans); 

    }
}
