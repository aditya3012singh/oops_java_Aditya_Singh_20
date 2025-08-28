import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any two nubers ");
        int x=sc.nextInt();
        int y=sc.nextInt();

        try {
            int z=x/y;
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
