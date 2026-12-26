public class SelfPracticeForLoop {

    // Q1. print 1 to 10 numbers

    // public static void main(String[] args) {
    //     for(int i = 1 ; i <= 10 ; i++){
    //         System.out.println(i);
    // }
    // }

//__________________________________________________________________________________________________________________ 
    
    // Q2. Write a Java program to print numbers from 10 to 1 (Reverse Counting).

    // public static void main(String[] args) {
    //     for (int i = 10; i >= 1; i--){
    //         System.out.println(i);
    //     }    }

// ____________________________________________________________________________________________________________________________________________________
    

    // Q3. Write a Java program to find the sum of numbers from 1 to 5.

    // public static void main(String[] args) {
    //     int sum = 0;

    //     for(int i = 1; i <= 5 ; i++ ){
    //         sum = sum + i;
    //     }
    //     System.out.println("sum =" + sum);
    // }

// ___________________________________________________________________________________________________________________________________________

    // Q4. Write a Java program to find the sum of even numbers from 1 to 10.

    // public static void main(String[] args) {
        
    //     int sum = 0;

    //     for(int i = 1 ; i <= 10; i++){
    //         if(i % 2 == 0){
    //             sum = sum + i;
    //         }
    //     }
    //     System.out.println("sum = " + sum);
    // }


// ____________________________________________________________________________________________________________________________________________


    // Q5.Write a Java program to print only odd numbers from 1 to 10.

    // public static void main(String[] args) {
        
    //     for (int i = 1; i <= 10 ; i ++){

    //         if(i % 2 !=0){
    //             System.out.println(i);
    //         }
            
    //     }
    // }

//_________________________________________________________________________________________________________________________________________________________


    // Q6. Write a Java program to find the factorial of a number. ex = 5

        // public static void main(String[] args) {
            
        //     int fact = 1;

        //     for (int i = 1; i <= 5; i ++){

        //         fact = fact * i;

        //     }
        //     System.out.println("Factorial = " + fact);
        // }

// ______________________________________________________________________________________________________________________________________


        // Write a Java program to print the multiplication table of 5.

        // public static void main(String[] args) {
        //     int num = 7;

        //     for (int i = 1; i<= 10; i++){

        //         System.out.println(num + "X" + i + "=" + (num * i));
        //     }

    
        // }

    
// _______________________________________________________________________________________________________________________________________________


    //Q9. Write a Java program to count even numbers from 1 to 10.

    // public static void main(String[] args) {
        
    //     int count = 0;

    //     for (int i = 1 ; i <= 10; i++){
            
    //         if ( i  % 2 == 0){
                
    //             count ++;
                
    //         }
            
    //     }
    //     System.out.println("count = " + count);
        
    // }


// ____________________________________________________________________________________________________________________________________


    // Q10. Count Odd Numbers from 1 to 20.

    // public static void main(String[] args) {
        
    //     int count = 0;

    //     for (int i = 1; i <= 20; i++){

    //         if(i % 2 != 0){
    //             count++;
    //         }
    //     }

    //     System.out.println("count = " + count);
    // }


// ________________________________________________________________________________________________________________________________________


    // Q11. Find the Largest Number from 5 Numbers?

    public static void main(String[] args) {
        int a = 10;
        int b = 25;
        int c = 15;
        int d = 40;
        int e = 30;

        int largest = a;

        
    if (b > largest) {
        largest = b;
    }

    if (c > largest) {
        largest = c;
    }

    if (d > largest) {
        largest = d;
    }

    if (e > largest) {
        largest = e;
    }

    System.out.println("Largest = " + largest);
        
    }

}