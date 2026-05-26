import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("enter two numbers: ");
            double x = scan.nextInt();
            double y = scan.nextInt();
            double z = x / y;
            System.out.println(x + " / " + y + " = " + z);

        } catch(Exception ex) {
            System.out.println("--- catch block---");
            System.out.println(ex.toString());

        } finally {
            System.out.println("---- finally block ----");
            System.out.println("Application Designed & developed by");
            System.out.println("team @abcCool");
            scan.close();
        }

        System.out.println("--DONE--");
    }
}