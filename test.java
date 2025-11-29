import java.util.Scanner;

class TestJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius: ");  // input message
        double r = sc.nextDouble();              // user input
        double area = 3.1416 * r * r;            // area formula

        System.out.println("The area of circle is: " + area);
    }
}
