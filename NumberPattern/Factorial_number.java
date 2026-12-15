package NumberPattern;
import java.util.*;
public class Factorial_number {
    public void  factorialNumber(int num){
      int fact=1;
         for(int i=1;i<=num;i++){
            fact = fact*i;
         }
         System.out.println("factorial value is : " + fact);
    }
    public void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        Factorial_number obj = new Factorial_number();
        obj.factorialNumber(num);
        sc.close();
    }
}
