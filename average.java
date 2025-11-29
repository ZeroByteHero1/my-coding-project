import java.util.Scanner;
class Average {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value1: ");
        int a = sc.nextInt();
        System.out.println("enter the value2:");
        int b = sc.nextInt();
        System.out.println("enter the value3: ");
        int c = sc.nextInt();
        int Average = (a+b+c)/3;
        System.out.println("result " +Average);
        
    }
}