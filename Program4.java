//Return Second Last Digit of a Number
import java.util.*;
public class Program4 {
    public static int secondLastDigit(int num) {
        num = Math.abs(num);  
        if (num < 10) {
            return -1; 
        }

        return (num / 10) % 10; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int input = sc.nextInt();

        int result = secondLastDigit(input);
        System.out.println("Second last digit: " + result);
    }
}
