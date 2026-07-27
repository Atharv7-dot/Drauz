// // import java.util.*;
// // public class Food
// // {
// import java.util.*;

// public class Signal/* 
// {
//     public static void main(String args[])
//     {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter Signal");
//         String signal = sc.nextLine();

//         if(signal.equals("Red"))
//         {
//             System.out.println("Stop");
//         }
//         else if(signal.equals("Yellow"))
//         {
//             System.out.println("Get Ready");
//         }
//         else if(signal.equals("Green"))
//         {
//             System.out.println("Go");
//         }
//         else
//         {
//             System.out.println("Invalid Signal");
//         }

//         sc.close();
//     }
// } 



// import java.util.*;

//     public class Sum

//     {
//         public static void main(String [] args)
        

        
//         {

//            int sum=0;

//             for(int i=1;i<=5;i++)
//             {
//                 sum=sum+i;
//                  System.out.println(sum);

//             }
            
           
//         }
//         }
    



// import java.util.*;

//     public class Sum

//     {
//         public static void main(String [] args)

//         {
//             Scanner sc=new Scanner(System.in);
//              System.out.println("Enter the No.");
//              int n=sc.nextInt();
//             int sum=0;
             
//              for(int i=1;i<=n;i++)
//              {
//                 sum=sum+i;
//                 System.out.println(sum);
//              }
             
        
//         }
//     }


    // import java.util.*;

    // public class SumOfOddNum

    // {
    //     public static void main(String [] args)
    //     {
    //         int sum=0;
            

    //         for(int i=1;i<=7;i++)
            
    //          {   if(i%2==0)
    //             {
    //                 continue;
    //             }

    //             sum=sum+i;
    //             System.out.println(sum);
    //         }
            



    //         }
    //     }




    //      import java.util.*;

    // public class FindOddNum

    // {
    //     public static void main(String [] args)
    //     {
            

    //         for(int i=1;i<=10;i++)
    //         {
    //             if(i%2==0)
    //             {
    //                 continue;
    //             }
    //             System.out.println(i);
    //         }
    //     }
    // }           


// import java.util.*;

// public class CountSheep
// {

// public static void main(String agrs[])
// {

// for(int i=1;i<=3;i++)
// {
//     for(int j=1;j<=4;j++)

//   { System.out.println("Sheep"+i+","+j); } 
// }}}



// import java.util.*;

// public class CountSingleDigit
// {

// public static void main(String agrs[])
// {
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Enter a No.");
//     int num=sc.nextInt();

//     int n=1;
    

//     while(n*n<=9)
//     {
//         System.out.println(n*n);

//         n++;
//     }
    
// }
// }



// import java.util.*;

// public class CountSingleDigit

// {
// public static void main(String agrs[])

//    { Scanner sc=new Scanner(System.in);
//     System.out.println("Enter a N");
//     int num=sc.nextInt();
// }
// }


// import java.util.*;

// public class CountChololate
// {
//     public static void main(String args[])
//     {
//     Scanner sc=new Scanner(System.in);
    
//     int sum=0;
    
//     for(int i=1;i<=3;i++)
//     {
//         System.out.println("Enter your chocolate");
//         int chocolate=sc.nextInt();
//         sum=sum+chocolate;
//         if(sum<=20)
//             break;

//     }
//     System.out.println("Total chocolate"+(sum-20));
// }
// }

//int nepotism:-
import java.util.*;

public class CountChololate 
{ 
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        int sum=0;
        int quota=20;
        for(int rno=1;rno<=5;rno++)
        {
            System.out.println("rno" +rno+"how many choloate have you bought");
            int chocolate=sc.nextInt();

            if((rno%2==1 && chocolate%2==0) || (rno%2==0 && chocolate%2==1))
                sum=sum+chocolate;
            else
                continue;
            if(sum>=20)
                break;
        }
        System.out.println("Quota reached , Total extra choco is" +(sum-quota));






        


    }
}
    
    