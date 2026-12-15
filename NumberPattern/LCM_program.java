package NumberPattern;
import java.util.*;
// public class LCM_program {
//     public int gcdProgram(int a, int b){
//       while(b!=0){
//         int rem = a%b;
//         a=b;
//         b= rem;
//       }
      
//       return a;
//     }

//     public void main(){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter 1st number: ");
//         int a = sc.nextInt();
//         System.out.println("the second number is: ");
//         int b = sc.nextInt();

//         LCM_program obj = new LCM_program();
//         int lcm = (a*b)/obj.gcdProgram(a, b);

//         System.out.println("longest common multiplier is :" + lcm);
        
//         sc.close();
//     }
// }


public class LCM_program {
public void main(){
 Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int lcm = Math.max(a, b);

        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                break;
            }
            lcm++;
        }

        System.out.println("LCM = " + lcm);

        sc.close();
    }
        
}