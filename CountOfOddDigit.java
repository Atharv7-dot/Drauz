import java.util.*;
public class CountOfOddDigit {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the mobile number");
        int num=sc.nextInt();

        int count=0;
        int count1=0;

        while(num>0)
        {
            int rem=num%10;
            if(rem%2==1)
            {
                count++;
            }
            else
            {
                count1++;
            }
            num=num/10;
        }
        System.out.println("count odd number"+count);
    }
}
