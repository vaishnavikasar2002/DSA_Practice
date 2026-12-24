import java.util.Scanner;

public class InputJavaEx {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        System.out.println("Enter name:"  +name);

        int age = sc.nextInt();
        System.out.println("Enter age :" +age);

        int a = sc.nextInt();
        System.out.println("Enter a Vaule :" +a);

        int b = sc.nextInt();
        System.out.println("Enter b Vaule :" +b);

        int c = a + b;
        System.out.println("Addition of a + b :" +c);

        sc.close();
        
    }
}