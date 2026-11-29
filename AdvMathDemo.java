
import java.util.Scanner;
import AdvMath.Trigonometry;

public class AdvMathDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of x in degrees: ");
        double x = sc.nextDouble();

        double rad = Math.toRadians(x);

        double y = Trigonometry.calculate(rad);

        System.out.println("y = sin(x) + cos(x) + tan(x)");
        System.out.println("Result = " + y);

        sc.close();
    }
}
