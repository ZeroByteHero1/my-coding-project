import java.util.Scanner ;
public class task6 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
     System.out.println("enter the name: " );
     String name = sc.nextLine();

     System.out.println("enter the age : ");
     int age = sc.nextInt();

     System.out.println("enter the CGPA");
     double CGPA = sc.nextDouble();

    
    System.out.println("student info");
    System.out.println("name" +name);
    System.out.println("age" +age);
    System.out.println("CGPA" +CGPA);

    }
}
