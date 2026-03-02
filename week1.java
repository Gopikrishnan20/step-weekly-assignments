import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int maths = sc.nextInt();
        System.out.print("Enter marks: ");
        int physics = sc.nextInt();
        System.out.print("Enter marks: ");
        int chemistry = sc.nextInt();

        float avg = (maths + physics + chemistry) / 3;
        
        System.out.println("Average marks is " + avg);
        sc.close();
    }
    
}
