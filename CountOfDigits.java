import java.util.Scanner;

public class CountOfDigits
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        
        int counter=0;
        int counter1=0;

        while(num>0)
        {
            int rem=num%10;
            if(rem%2==1)
            {
                counter++;
            }
            num=num/10;
        }
        System.out.println(counter);
    }
}  

