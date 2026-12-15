package NumberPattern;
import java.util.*;
public class Fibonacci_series {
      public void fibonacciSeries(int num){

            int a=0;
            int b=1;
            System.out.print(a + " " + b);
            for(int i=2;i<num;i++){
               int c = a+b;
               System.out.print(" " + c);
                  a=b;
                  b=c;
            }
      }

      public void main(){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number: ");
            int num = sc.nextInt();
            Fibonacci_series obj = new Fibonacci_series();
            obj.fibonacciSeries(num);
            sc.close();
      }
}