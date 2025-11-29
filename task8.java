import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the empolyee name : ");
        String empolyeename = sc.nextLine();

        System.out.println("enter the basicselary : ");
        double BasicSelary = sc.nextDouble();

        System.out.println(" bonusPercent :");
        double bonusPercent = sc.nextDouble();

        double totalselary = BasicSelary + (BasicSelary * bonusPercent / 100);

        System.out.println("name"+empolyeename);
        System.out.println("basic selary" +BasicSelary);
        System.out.println("bonusPercent" +bonusPercent+"%");
        System.out.println("total selary "+totalselary);
    }
}
