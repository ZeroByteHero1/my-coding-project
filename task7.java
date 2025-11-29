import java.util.Scanner;
public class task7{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("enter the name: ");
    String name = sc.nextLine();

    System.out.print("enter the age");
    int age = sc.nextInt();

    System.out.print("enter the CGPA ");
    double CGPA = sc.nextDouble();

    System.out.print("enter the ispassed (true/false) ");
    boolean idpassed = sc.nextBoolean();

    System.out.println("name"+name);
    System.out.println("age"+age);
    System.out.println("CGPA" +CGPA);
    System.out.println("idpassed"+idpassed);
}
}