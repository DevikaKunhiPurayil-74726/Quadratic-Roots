import java.util.Scanner;

public class Quardratic {
     static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter value of a: ");
        float a = input.nextFloat();

        System.out.print("Enter value of b: ");
        float b = input.nextFloat();

        System.out.print("Enter value of c: ");
        float c = input.nextFloat();


        if (a == 0) {
            System.out.println("This is not a quadratic equation.");
            return;
        }


        float delta = (b * b) - (4 * a * c);

        int numberOfRoots;


        if (delta > 0) {
            numberOfRoots = 2;
        } else if (delta == 0) {
            numberOfRoots = 1;
        } else {
            numberOfRoots = 0;
        }


        switch (numberOfRoots) {
            case 2:
                float x1 = (float) ((-b + Math.sqrt(delta)) / (2 * a));
                float x2 = (float) ((-b - Math.sqrt(delta)) / (2 * a));

                System.out.printf("x1 = %.2f\n", x1);
                System.out.printf("x2 = %.2f\n", x2);
                break;

            case 1:
                float x = -b / (2 * a);
                System.out.printf("x = %.2f\n", x);
                break;

            case 0:
                System.out.println("No real roots.");
                break;
        }

        input.close();
    }
}
