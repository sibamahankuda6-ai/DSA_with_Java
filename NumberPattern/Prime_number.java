package NumberPattern;

public class Prime_number {
    public void primeNumber(int num){
         int count=0;
      for(int i=1;i<=num;i++){
       
        if(num%i==0){
            count++;
        }
        
      }
      if(count==2){
            System.out.println("The number is a prime number");
        }
        else{
            System.out.println("Number is not a prime number");
        }
    }

    public void main(){
        int num=12;
        Prime_number obj = new Prime_number();

        obj.primeNumber(num);
       

    }
}
