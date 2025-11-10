import java.util.Scanner;

public class sumNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0;
        
         System.out.println("Factors:");

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.println(i +" ");
                sum += i;   
            }
           
        }

        System.out.println("Output:" +sum);

       sc.close();
    }
}
