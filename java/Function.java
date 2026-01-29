
import java.util.Scanner;

//  -------------- name Function--------------
// import java.util.*;
// public class Function {
//     public static void printMyName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String name =sc.next();
//         printMyName(name);
//     }
// }


// ------------------------sum Function-------------------
//  import java.util.*;

//  public class Function {
 
//     public static int calculatersum(int a,int b) {
//         int sum =a+b;
//         return sum;
        
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//          int a = sc.nextInt();
//          int b= sc.nextInt();
         
//          int sum = calculatersum(a, b);
//          System.out.println("sum of to number"+sum);
//     }
//  }


// public class Function {
//     public static  int claculateProduct(int a, int b) {
//         return a*b;
        
//     }
// public static void main(String[] args) {
//     Scanner sc= new Scanner (System.in);
//    int a= sc.nextInt();
//    int b =sc.nextInt();
//    int multiply =(a*b);
//    System.out.println("product of 2 Number  "+multiply);
// }
    
// }



// -------------------factorial-----------------

public class Function {

    public static void PrintFactorail(int n ){
    // Loop
    if(n<0){
        System.out.println("invalid number");
        return;
    }
        
int factorial =1;
for( int i=n; i>=1; i--){
    factorial =factorial*i;
}
System.out.println(factorial*1);
return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        PrintFactorail(n);
    }
}