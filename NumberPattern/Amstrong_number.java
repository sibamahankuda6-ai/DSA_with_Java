package NumberPattern;
import java.util.*;
public class Amstrong_number {
    public void amstrongNumber(int num){
        int sum=0;
        int rem=0;
        int n=num;
        while(num>0){
            rem = num%10;
            sum = sum+(rem*rem*rem);
            num = num/10;
        }
        if(n==sum){
            System.out.println("The number is a amstrong number");
        }
        else {
            System.out.println("The number is not a amstrong number");
        }
    }
    public void main(){
        Scanner sc= new Scanner(System.in);
         System.out.println("Enter a number");
         int num = sc.nextInt();

         Amstrong_number obj = new Amstrong_number();
         obj.amstrongNumber(num);
         sc.close();
    }
}
