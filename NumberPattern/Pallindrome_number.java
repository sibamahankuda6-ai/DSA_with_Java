package NumberPattern;
import java.util.*;

public class Pallindrome_number {
    public void pallindrome_number(int num){
        int rem=0;
        int reverse =0;
        int n=num;
        while(num>0){
           rem = num%10;
           reverse = reverse*10+rem;
           num = num/10;
        }
        if(n==reverse){
            System.out.println("number is a pallindrome number");
        }
        else{
            System.out.println("number is not a pallimdrome number");
        }
    }

    public void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int  num = sc.nextInt();

        Pallindrome_number obj = new Pallindrome_number();
        obj.pallindrome_number(num);
        
sc.close();
    }
}
