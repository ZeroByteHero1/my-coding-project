import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("my name is ");
        String name = sc.nextLine();

        System.out.println("depatment");
        String dep = sc.nextLine();

        System.out.println("roll");
        Integer roll = sc.nextInt();

        System.out.println("my name is "+name);
        System.out.println("depertment: " +dep);
        System.out.println("roll " +roll );
    }
}
