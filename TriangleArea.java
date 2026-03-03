import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base in cm: ");
        double baseCm = sc.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightCm = sc.nextDouble();

        double areaCm = 0.5 * baseCm * heightCm;
        double cmPerIn = 2.54;
        double areaIn = areaCm / (cmPerIn * cmPerIn);

        System.out.println("The Area of the triangle in sq in is " + areaIn + " and sq cm is " + areaCm);
        sc.close();
    }
}