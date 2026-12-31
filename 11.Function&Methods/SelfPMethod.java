public class SelfPMethod {

    // Question 1: Print Your Name Using Method

    // static void displayName() {
    // System.out.println("vaishnavi");
    // }

    // public static void main(String[] args) {

    // displayName();
    // displayName();
    // displayName();

    // }

    // ------------------------------------------------------------------------------------------------------------

    // Question 2: Print Numbers Using Method

    // static void printNumbers(){

    // for(int i=1; i<=10; i++){
    // System.out.println(i);
    // }
    // }

    // public static void main(String[] args) {
    // printNumbers();
    // }

    // ---------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Question 3: Sum of Numbers Using Method

    // static void calculateSum(){
    // int sum = 0;

    // for(int i = 1; i<=10;i++){
    // sum = sum + i;

    // }
    // System.out.println("Sum = " + sum);
    // }

    // public static void main(String[] args) {
    // calculateSum();
    // }

    // ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Question 4: Even Numbers Using Method

    // static void printEven(){

    // for(int i = 1; i <= 20; i++){
    // if( i % 2 == 0){
    // System.out.println(i);
    // }
    // }

    // }

    // public static void main(String[] args) {

    // printEven();
    // }

    // ----------------------------------------------------------------------------------------------------------------------------------------------------

    // Topic: Types of Methods -
    // Question: Print Table Using Method

    // static void printTable(){

    // int n = 5;
    // for(int i = 1; i <=10; i++){

    // System.out.println(n + "x" + i + "=" + n*i);
    // }

    // }

    // public static void main(String[] args) {
    // printTable();
    // }

    // -------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Type 2: With Parameters + No Return Value
    // Question: Calculate Square Using Method

    // static void calculateSquare(int num){

    // System.out.println("Square of " + num + "=" + num*num);

    // }

    // public static void main(String[] args) {
    // calculateSquare(5);
    // calculateSquare(7);
    // calculateSquare(10);
    // }

    // ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Type 3 – No Parameters + Return Value
    // Question: Calculate Cube Using Return Method

    // static int calculateCube(){
    // int num = 5;
    // return num*num*num;
    // }
    // public static void main(String[] args) {
    // int result = calculateCube();
    // System.out.println("Cube = " + result);
    // }

    // -------------------------------------------------------------------------------------------------------------------------------------

    // Question: Find Largest Number Using Return Method

    // static int findLargest() {

    // int a = 10;
    // int b = 25;
    // int c = 15;

    // if (a > b && a > c) {
    // return a;
    // } else if (b > a && b > c) {
    // return b;
    // } else {
    // return c;
    // }

    // }

    // public static void main(String[] args) {

    // int result = findLargest();
    // System.out.println("Largest Number = " + result);
    // }

    // ---------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Type 4 – With Parameters + Return Value

    static int multiply(int a, int b) {

        return a * b;

    }

    public static void main(String[] args) {

        int result = multiply(5, 2);
        int result1 = multiply(7, 3);
        int result2 = multiply(10, 5);

        System.out.println("Multipliccation = " + result);
        System.out.println("Multipliccation = " + result1);
        System.out.println("Multipliccation = " + result2);
    }

}
