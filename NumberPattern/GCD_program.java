package NumberPattern;
import java.util.*;
public class GCD_program {
    public void gcdProgram(int a, int b){
      while(b!=0){
        int rem = a%b;
        a=b;
        b= rem;
      }
      System.out.println("the gretest common divisor is " + a);

    }

    public void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number: ");
        int a = sc.nextInt();
        System.out.println("the second number is: ");
        int b = sc.nextInt();

        GCD_program obj = new GCD_program();
        obj.gcdProgram(a, b);
        sc.close();
    }
}
